### **Các Từ Khóa trong `module-info.java`:**

Khi làm việc với Java Platform Module System (JPMS), các từ khóa **`exports`**, **`requires`**, **`provides`**, và **`uses`** là các thành phần quan trọng trong file `module-info.java`. Dưới đây là giải thích chi tiết và cách chúng hoạt động:

---

### **1. `exports`:**
- **Ý nghĩa:**
    - Dùng để **xuất** các package từ một module để cho phép các module khác sử dụng.
    - Khi không dùng `exports`, các package trong module sẽ bị **ẩn** (encapsulated) và không thể truy cập từ bên ngoài.

- **Cú pháp:**
  ```java
  exports <package-name>;
  ```

- **Ví dụ:**
  ```java
  module my.module {
      exports com.example.myapi;
  }
  ```
  Package `com.example.myapi` sẽ được các module khác truy cập.

- **Lưu ý:**
    - Chỉ các lớp **public** trong package được xuất mới có thể truy cập.
    - Package không được khai báo trong `exports` sẽ **không truy cập được** từ module khác.

---

### **2. `requires`:**
- **Ý nghĩa:**
    - Dùng để khai báo rằng module này **phụ thuộc** vào module khác.
    - Khi một module yêu cầu module khác, nó có quyền sử dụng các package được module đó xuất (`exports`).

- **Cú pháp:**
  ```java
  requires <module-name>;
  ```

- **Ví dụ:**
  ```java
  module my.consumer {
      requires my.provider;
  }
  ```
  Module `my.consumer` có thể truy cập các package được `my.provider` xuất.

- **Lưu ý:**
    - `requires transitive`: Khi module A yêu cầu module B bằng `requires transitive`, các module yêu cầu A cũng được yêu cầu module B.

  **Ví dụ:**
  ```java
  module B {
      exports com.example.b;
  }
  
  module A {
      requires transitive B;
  }
  
  module C {
      requires A; // C cũng có thể sử dụng com.example.b từ B
  }
  ```

---

### **3. `provides`:**
- **Ý nghĩa:**
    - Dùng để khai báo rằng module này **cung cấp một dịch vụ** (service) bằng cách triển khai một interface hoặc lớp abstract được khai báo trước.

- **Cú pháp:**
  ```java
  provides <service-type> with <implementation>;
  ```

- **Ví dụ:**
  ```java
  module my.provider {
      requires my.api;
      provides com.example.api.MyService with com.example.impl.MyServiceImpl;
  }
  ```
  Module `my.provider` cung cấp một triển khai cho `MyService`.

- **Lưu ý:**
    - `provides` luôn đi kèm với một lớp triển khai cụ thể.
    - Tên `service-type` phải khớp với interface hoặc lớp abstract đã định nghĩa trong module API.

---

### **4. `uses`:**
- **Ý nghĩa:**
    - Dùng để khai báo rằng module này sẽ **sử dụng một dịch vụ** (service) được cung cấp bởi module khác.

- **Cú pháp:**
  ```java
  uses <service-type>;
  ```

- **Ví dụ:**
  ```java
  module my.consumer {
      requires my.api;
      uses com.example.api.MyService;
  }
  ```
  Module `my.consumer` sẽ sử dụng dịch vụ `MyService`.

- **Lưu ý:**
    - `uses` thường được sử dụng với `ServiceLoader` để tải dịch vụ tại runtime.

---

### **Sự Kết Hợp Các Từ Khóa**

Dưới đây là một ví dụ đầy đủ để minh họa cách kết hợp `exports`, `requires`, `provides`, và `uses`:

#### **1. Module API**
```java
module my.api {
    exports com.example.api;
}
```
- `my.api` xuất package `com.example.api`, nơi định nghĩa interface dịch vụ.

#### **2. Module Provider**
```java
module my.provider {
    requires my.api;
    provides com.example.api.MyService with com.example.impl.MyServiceImpl;
}
```
- `my.provider` triển khai dịch vụ `MyService` và cung cấp dịch vụ này.

#### **3. Module Consumer**
```java
module my.consumer {
    requires my.api;
    uses com.example.api.MyService;
}
```
- `my.consumer` sử dụng dịch vụ `MyService`.

#### **Code Mẫu**
**Interface trong `my.api`:**
```java
package com.example.api;

public interface MyService {
    String greet(String name);
}
```

**Triển khai trong `my.provider`:**
```java
package com.example.impl;

import com.example.api.MyService;

public class MyServiceImpl implements MyService {
    @Override
    public String greet(String name) {
        return "Hello, " + name;
    }
}
```

**Consumer sử dụng dịch vụ:**
```java
package com.example.consumer;

import com.example.api.MyService;
import java.util.ServiceLoader;

public class Main {
    public static void main(String[] args) {
        ServiceLoader<MyService> loader = ServiceLoader.load(MyService.class);
        loader.forEach(service -> System.out.println(service.greet("World")));
    }
}
```

---

### **Tóm Tắt Sử Dụng**

| Từ Khóa       | Ý Nghĩa                                                                                              | Ví dụ                                                                                      |
|----------------|-----------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------|
| `exports`      | Xuất các package để module khác có thể truy cập.                                                     | `exports com.example.myapi;`                                                              |
| `requires`     | Khai báo phụ thuộc vào module khác.                                                                  | `requires my.provider;`                                                                   |
| `provides`     | Cung cấp một dịch vụ (service).                                                                      | `provides com.example.api.MyService with com.example.impl.MyServiceImpl;`                 |
| `uses`         | Sử dụng một dịch vụ (service).                                                                       | `uses com.example.api.MyService;`                                                         |

Hiểu rõ cách kết hợp các từ khóa này sẽ giúp bạn xây dựng các ứng dụng modular mạnh mẽ, linh hoạt, và sẵn sàng cho các bài kiểm tra trong OCP Java 11.