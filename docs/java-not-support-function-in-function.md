## Tại sao trong Java không thể truyền function làm đối số của function khác, hãy giải thích và lấy ví dụ minh họa

Trong Java, không thể truyền trực tiếp một function (hàm) như một đối số của function khác vì Java không hỗ trợ hàm bậc cao (higher-order functions) như trong các ngôn ngữ functional programming (ví dụ: JavaScript, Python). Tuy nhiên, Java có thể đạt được hiệu quả tương tự bằng cách sử dụng **interface**, **anonymous class**, hoặc **lambda expressions**.

---

## 💡 Lý do không thể truyền function trực tiếp:
1. **Java không có "function type"**
    - Trong một số ngôn ngữ khác như JavaScript hoặc Python, function là một kiểu dữ liệu có thể gán vào biến hoặc truyền như một đối số.
    - Trong Java, các phương thức luôn thuộc về một class hoặc một instance, không thể tồn tại độc lập như các function ở các ngôn ngữ khác.

2. **Java là ngôn ngữ hướng đối tượng (OOP)**
    - Java tuân thủ mô hình OOP chặt chẽ, do đó thay vì truyền trực tiếp một function, chúng ta phải đóng gói logic của function bên trong một **interface** hoặc một **object**.

---

## 🔹 Cách giải quyết: Dùng Interface hoặc Lambda

Mặc dù không thể truyền function trực tiếp, nhưng có thể đạt được kết quả tương tự bằng cách sử dụng:
- **Interface với phương thức trừu tượng**
- **Anonymous class**
- **Lambda expressions** (kể từ Java 8)
- **Functional interface** (các interface chỉ có một phương thức trừu tượng)

---

## 🚀 Ví dụ minh họa

### 1️⃣ Sử dụng Interface
Chúng ta có thể định nghĩa một interface chứa phương thức mà chúng ta muốn truyền:

```java
interface MathOperation {
    int operate(int a, int b);
}

public class FunctionAsParameter {
    static int applyOperation(int x, int y, MathOperation operation) {
        return operation.operate(x, y);
    }

    public static void main(String[] args) {
        MathOperation addition = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };

        int result = applyOperation(5, 3, addition);
        System.out.println("Result: " + result); // Output: Result: 8
    }
}
```

---

### 2️⃣ Sử dụng Lambda Expression (Java 8+)
Lambda giúp code ngắn gọn hơn:

```java
public class LambdaExample {
    public static void main(String[] args) {
        MathOperation addition = (a, b) -> a + b;
        MathOperation multiplication = (a, b) -> a * b;

        int sum = applyOperation(5, 3, addition);
        int product = applyOperation(5, 3, multiplication);

        System.out.println("Sum: " + sum); // Output: Sum: 8
        System.out.println("Product: " + product); // Output: Product: 15
    }

    static int applyOperation(int x, int y, MathOperation operation) {
        return operation.operate(x, y);
    }
}
```

---

### 3️⃣ Sử dụng Functional Interface có sẵn (Java 8+)
Java cung cấp sẵn `java.util.function` với các functional interface như `BiFunction<T, U, R>`:

```java
import java.util.function.BiFunction;

public class FunctionalInterfaceExample {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> addition = (a, b) -> a + b;
        BiFunction<Integer, Integer, Integer> multiplication = (a, b) -> a * b;

        System.out.println("Sum: " + addition.apply(5, 3)); // Output: Sum: 8
        System.out.println("Product: " + multiplication.apply(5, 3)); // Output: Product: 15
    }
}
```

---

## ✅ Kết luận
- Java không hỗ trợ truyền function trực tiếp do không có kiểu function độc lập.
- Có thể đạt được hiệu quả tương tự bằng cách sử dụng **interface**, **anonymous class**, **lambda expressions**, hoặc **functional interfaces**.
- Java 8 giúp việc truyền function trở nên dễ dàng hơn thông qua lambda và functional interface.

⏩ Nếu bạn làm việc nhiều với lập trình hàm trong Java, bạn có thể tận dụng các interface có sẵn trong `java.util.function`.