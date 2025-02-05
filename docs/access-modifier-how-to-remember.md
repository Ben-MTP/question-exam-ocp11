## 🔍 **Access Modifiers trong Java – Giải thích Chi Tiết**

Access Modifiers (Bộ điều chỉnh truy cập) trong Java kiểm soát **phạm vi (scope) và quyền truy cập** của các thành phần như class, biến, phương thức và constructor trong chương trình.

Có **4 loại Access Modifiers** trong Java:

| Modifier | Class | Package | Subclass | Bất kỳ nơi nào |
|----------|--------|----------|----------|--------------|
| `public` | ✅ | ✅ | ✅ | ✅ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| _(default)_ | ✅ | ✅ | ❌ | ❌ |
| `private` | ✅ | ❌ | ❌ | ❌ |

---

## 🏷️ **1. `public` (Công khai)**
- **Có thể truy cập từ bất kỳ đâu**, kể cả bên ngoài package.
- **Dùng khi muốn một thành phần hoàn toàn mở để sử dụng**.

📌 **Ví dụ:**
```java
package demo;

public class PublicExample {
    public String message = "Hello, World!";
    
    public void display() {
        System.out.println(message);
    }
}
```
```java
package test;

import demo.PublicExample;

public class TestPublic {
    public static void main(String[] args) {
        PublicExample obj = new PublicExample();
        System.out.println(obj.message); // ✅ Truy cập được
        obj.display(); // ✅ Truy cập được
    }
}
```
✔ **Kết quả:** Chương trình chạy bình thường dù `TestPublic` ở package khác.

---

## 🏷️ **2. `protected` (Bảo vệ)**
- **Truy cập được trong cùng package và các subclass ở package khác**.
- **Dùng khi muốn hạn chế truy cập từ bên ngoài, nhưng vẫn cho phép kế thừa**.

📌 **Ví dụ:**
```java
package demo;

public class ProtectedExample {
    protected String message = "Hello from protected!";
    
    protected void display() {
        System.out.println(message);
    }
}
```
```java
package test;
import demo.ProtectedExample;

public class TestProtected extends ProtectedExample {
    public static void main(String[] args) {
        TestProtected obj = new TestProtected();
        System.out.println(obj.message); // ✅ Truy cập được qua kế thừa
        obj.display(); // ✅ Truy cập được qua kế thừa
    }
}
```
✔ **Kết quả:** Truy cập thành công vì `TestProtected` kế thừa `ProtectedExample`.

⚠ **Lưu ý:** Nếu không kế thừa (`extends`), sẽ không truy cập được từ package khác.

---

## 🏷️ **3. _(default)_ (Mặc định / Không có modifier)**
- **Truy cập được trong cùng package, nhưng không thể truy cập từ package khác**.
- **Dùng khi không muốn lộ thành phần ra ngoài package**.

📌 **Ví dụ:**
```java
package demo;

class DefaultExample {
    String message = "Hello from default!";
    
    void display() {
        System.out.println(message);
    }
}
```
```java
package test;

import demo.DefaultExample;

public class TestDefault {
    public static void main(String[] args) {
        DefaultExample obj = new DefaultExample(); // ❌ Lỗi: Không truy cập được
        obj.display(); // ❌ Lỗi: Không truy cập được
    }
}
```
❌ **Kết quả:** Lỗi biên dịch vì `DefaultExample` không thể truy cập từ package khác.

---

## 🏷️ **4. `private` (Riêng tư)**
- **Chỉ có thể truy cập bên trong cùng class**.
- **Dùng khi muốn bảo vệ dữ liệu khỏi mọi tác động bên ngoài**.

📌 **Ví dụ:**
```java
package demo;

class PrivateExample {
    private String secret = "This is private!";
    
    private void display() {
        System.out.println(secret);
    }
    
    public void show() {
        display(); // ✅ Có thể gọi từ trong class
    }
}
```
```java
package test;

import demo.PrivateExample;

public class TestPrivate {
    public static void main(String[] args) {
        PrivateExample obj = new PrivateExample();
        System.out.println(obj.secret); // ❌ Lỗi: Không truy cập được
        obj.display(); // ❌ Lỗi: Không truy cập được
        obj.show(); // ✅ Có thể gọi vì show() là public
    }
}
```
✔ **Cách đúng:** Truy cập thông qua phương thức public (`show()`).

---

## 🧠 **Mẹo Nhớ Access Modifiers**
### 🎯 **Tưởng tượng như cửa nhà**
1. **`public` (Mở toang cửa):** Ai cũng vào được, không giới hạn.
2. **`protected` (Người trong nhà & họ hàng vào được):** Cùng package và subclass có thể vào.
3. **_(default)_ (Chỉ người trong nhà vào được):** Cùng package truy cập được, ngoài package thì không.
4. **`private` (Khóa chặt cửa phòng):** Chỉ chủ nhà (class) vào được.

### 🎯 **Hình ảnh hóa**
```
+------------+------------------+---------------+---------------+---------------+
| Modifier   | Truy cập trong   | Truy cập ngoài| Truy cập trong| Truy cập ngoài|
|            | class            | cùng package  | subclass khác | package khác  |
+------------+------------------+---------------+---------------+---------------+
| public     | ✅                | ✅             | ✅             | ✅             |
| protected  | ✅                | ✅             | ✅             | ❌             |
| default    | ✅                | ✅             | ❌             | ❌             |
| private    | ✅                | ❌             | ❌             | ❌             |
+------------+------------------+---------------+---------------+---------------+
```

---

## 📌 **Khi nào sử dụng Access Modifiers?**
| Trường hợp | Modifier phù hợp |
|------------|----------------|
| Muốn cho phép truy cập từ mọi nơi | `public` |
| Muốn chỉ subclass hoặc cùng package truy cập | `protected` |
| Muốn giới hạn trong cùng package | _(default)_ |
| Muốn che giấu hoàn toàn, chỉ class đó truy cập được | `private` |

---

## 🎯 **Tóm tắt**
- `public` → Truy cập từ mọi nơi.
- `protected` → Truy cập từ cùng package + subclass.
- _(default)_ → Truy cập trong cùng package.
- `private` → Chỉ truy cập bên trong class.

✔ **Hãy nhớ:**
- **Dùng `private`** để **bảo vệ dữ liệu** (Encapsulation).
- **Dùng `public`** khi cần cho phép truy cập từ bên ngoài.
- **Dùng `protected`** khi muốn subclass kế thừa.
- **Dùng _(default)_** nếu muốn giới hạn trong package.

🚀 **Áp dụng hợp lý sẽ giúp code bảo mật hơn và dễ bảo trì hơn!**