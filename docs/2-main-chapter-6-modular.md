### Chapter 6: Modular Applications

#### 1. **Migration to a Modular Application**

##### a. **Migrate the Application from Java SE 8 to SE 11**

- **Khái niệm**: Java 9 giới thiệu hệ thống module, giúp bạn chia nhỏ ứng dụng thành các module độc lập, dễ quản lý và bảo trì hơn. Khi chuyển từ Java SE 8 (không có module) sang Java SE 11 (hỗ trợ module), bạn có thể cần thực hiện quá trình chuyển đổi, trong đó có hai chiến lược chính: *top-down* và *bottom-up*.

- **Top-down migration**: Bạn bắt đầu bằng cách tạo một module gốc (root module) và dần dần chia nhỏ các phần của ứng dụng thành các module con. Trong cách tiếp cận này, bạn thiết lập module gốc có thể truy cập được bởi tất cả các module khác. Từ đó, bạn tiếp tục chia nhỏ các thành phần khác của ứng dụng vào các module.

- **Bottom-up migration**: Bạn bắt đầu bằng cách chuyển các phần nhỏ của ứng dụng thành các module trước, sau đó từ từ xây dựng lên đến module gốc. Cách tiếp cận này thường được sử dụng khi bạn có một số phần của ứng dụng dễ tách ra thành các module riêng biệt.

- **Splitting a Java SE 8 Application into Modules**: Khi chia ứng dụng Java SE 8 thành các module, bạn cần xác định các gói (package) liên quan và phân chia chúng thành các module logic. Một ứng dụng có thể có nhiều module, mỗi module sẽ chứa các gói liên quan đến chức năng cụ thể.

**Ví dụ**: Giả sử bạn có một ứng dụng quản lý sách. Trong Java SE 8, tất cả các gói của bạn nằm trong cùng một không gian tên (namespace). Khi chuyển sang Java SE 11, bạn có thể chia thành các module như sau:

- Module `bookstore.api`: Chứa các giao diện và lớp liên quan đến API của ứng dụng.
- Module `bookstore.service`: Chứa các lớp xử lý logic của ứng dụng.
- Module `bookstore.model`: Chứa các lớp mô hình dữ liệu.

```text
bookstore.api
  |-- com.bookstore.api
bookstore.service
  |-- com.bookstore.service
bookstore.model
  |-- com.bookstore.model
```

Mỗi module sẽ có một file `module-info.java` xác định các yêu cầu và xuất các gói của nó. Ví dụ:

```java
// bookstore.api/module-info.java
module bookstore.api {
    exports com.bookstore.api;
}
```

##### b. **Use jdeps to Determine Dependencies and Address Cyclic Dependencies**

- **jdeps**: Là công cụ dòng lệnh đi kèm với JDK, giúp phân tích các dependency của lớp Java. Nó cho bạn biết lớp nào phụ thuộc vào lớp nào, giúp xác định các dependency giữa các module và tìm ra các phụ thuộc tuần hoàn (cyclic dependencies).

**Ví dụ sử dụng jdeps**:

```bash
jdeps -s -cp . bookstore.service.jar
```

Lệnh trên sẽ hiển thị các dependency của `bookstore.service.jar` theo định dạng đơn giản.

- **Cyclic dependencies**: Là khi hai hoặc nhiều module phụ thuộc vào nhau, dẫn đến tình trạng không thể khởi tạo đúng cách. Để giải quyết, bạn có thể:
  - Tái cấu trúc các module để loại bỏ phụ thuộc tuần hoàn.
  - Sử dụng kỹ thuật *dependency inversion*, tức là trừu tượng hóa phần phụ thuộc thành một module khác mà cả hai module ban đầu có thể phụ thuộc vào.

#### 2. **Services in a Modular Application**

##### a. **Describe the Components of Services Including Directives**

- **Service**: Trong hệ thống module của Java, service là một cơ chế để một module cung cấp chức năng cho các module khác mà không cần phải biết rõ về các chi tiết triển khai của module đó. Service bao gồm ba thành phần chính:
  - **Service type**: Một giao diện hoặc một lớp trừu tượng xác định chức năng của dịch vụ.
  - **Service provider**: Một lớp cụ thể triển khai service type.
  - **Service consumer**: Một module hoặc lớp sử dụng service type.

- **Directives** trong `module-info.java`:
  - `provides` directive: Được sử dụng để khai báo rằng một module cung cấp một triển khai cụ thể của một service.
  - `uses` directive: Được sử dụng để khai báo rằng một module sẽ sử dụng một service type nào đó.

**Ví dụ**:

```java
// bookstore.payment/module-info.java
module bookstore.payment {
    provides com.bookstore.payment.PaymentService
        with com.bookstore.payment.impl.CreditCardPaymentService;
}
```

##### b. **Design a Service Type, Load Services Using ServiceLoader**

- **Service type**: Thiết kế một interface hoặc lớp trừu tượng để đại diện cho dịch vụ.

```java
// com/bookstore/payment/PaymentService.java
package com.bookstore.payment;

public interface PaymentService {
    void processPayment(double amount);
}
```

- **Service provider**: Triển khai interface và đăng ký module như là một provider.

```java
// com/bookstore/payment/impl/CreditCardPaymentService.java
package com.bookstore.payment.impl;

import com.bookstore.payment.PaymentService;

public class CreditCardPaymentService implements PaymentService {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of " + amount);
    }
}
```

- **Loading services using ServiceLoader**: Sử dụng `ServiceLoader` để tải và sử dụng dịch vụ mà không cần biết chi tiết triển khai.

```java
// bookstore.app/Main.java
import com.bookstore.payment.PaymentService;
import java.util.ServiceLoader;

public class Main {
    public static void main(String[] args) {
        ServiceLoader<PaymentService> loader = ServiceLoader.load(PaymentService.class);
        for (PaymentService service : loader) {
            service.processPayment(100.0);
        }
    }
}
```

**Giải thích**:
- `ServiceLoader` sẽ tự động phát hiện và tải các dịch vụ được khai báo trong module mà không cần chỉ rõ tên lớp cụ thể, điều này tăng cường khả năng mở rộng của ứng dụng.

##### c. **Check for Dependencies of Services Including Consumer and Provider Modules**

- **Kiểm tra phụ thuộc giữa các module**: Bạn cần đảm bảo rằng các module consumer (người dùng) và provider (người cung cấp) có thể tương tác với nhau một cách đúng đắn. Đảm bảo rằng tất cả các module sử dụng service type và cung cấp service đều được khai báo chính xác trong `module-info.java`.

**Ví dụ**:

```java
// bookstore.app/module-info.java
module bookstore.app {
    requires bookstore.payment;
    uses com.bookstore.payment.PaymentService;
}
```

**Tóm tắt**: Chương này giúp bạn hiểu cách di chuyển một ứng dụng từ Java SE 8 sang Java SE 11 bằng cách sử dụng hệ thống module, cách sử dụng `jdeps` để quản lý phụ thuộc và giải quyết các phụ thuộc tuần hoàn. Bạn cũng học cách thiết kế và sử dụng dịch vụ trong hệ thống module của Java, từ đó làm tăng khả năng mở rộng và bảo trì của ứng dụng.