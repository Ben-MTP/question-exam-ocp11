## Phần này bạn giải thích rõ hơn, về cách nhớ chức năng của chúng, vai trò tồn tại của chúng. Khi nào thì sử dụng cái nào. Giải thích kỹ và lấy ví dụ minh họa

# 🔍 **Functional Interface trong `java.util.function` - Giải thích Chi Tiết**

Java 8 giới thiệu package `java.util.function` chứa nhiều **functional interface** chuẩn để hỗ trợ lập trình hàm (functional programming). Các interface này giúp bạn truyền logic (hàm) như một đối số mà không cần định nghĩa interface thủ công.

---

## 📌 **Nhóm Functional Interface Chính**
Dưới đây là các functional interface quan trọng nhất, được chia thành 4 nhóm:

| Functional Interface | Đầu vào | Kết quả | Mô tả |
|----------------------|---------|--------|--------------------------------|
| **Function<T, R>** | `T` | `R` | Nhận một giá trị, trả về một giá trị khác. |
| **BiFunction<T, U, R>** | `T, U` | `R` | Nhận hai giá trị, trả về một giá trị khác. |
| **Consumer<T>** | `T` | `void` | Nhận một giá trị, không trả về kết quả nào (chỉ thực hiện hành động). |
| **BiConsumer<T, U>** | `T, U` | `void` | Nhận hai giá trị, không trả về kết quả nào. |
| **Supplier<T>** | Không có | `T` | Không nhận đầu vào, trả về một giá trị. |
| **Predicate<T>** | `T` | `boolean` | Nhận một giá trị, trả về `true/false`. |
| **BiPredicate<T, U>** | `T, U` | `boolean` | Nhận hai giá trị, trả về `true/false`. |
| **UnaryOperator<T>** | `T` | `T` | Nhận một giá trị, trả về một giá trị cùng kiểu. |
| **BinaryOperator<T>** | `T, T` | `T` | Nhận hai giá trị, trả về một giá trị cùng kiểu. |

---

# 🏷 **1️⃣ Function<T, R> - Chuyển đổi một giá trị**
- **Khi nào dùng?** Khi bạn có một đầu vào và muốn chuyển đổi nó sang kiểu khác.
- **Ví dụ thực tế:** Chuyển đổi chuỗi thành số nguyên.

### 📌 **Ví dụ**
```java
import java.util.function.Function;

public class FunctionExample {
    public static void main(String[] args) {
        Function<String, Integer> stringToLength = str -> str.length();
        System.out.println("Length of 'Java': " + stringToLength.apply("Java")); // Output: 4
    }
}
```

🔹 **Cách nhớ:**
- `Function<T, R>` = *Input `T` → Output `R`*
- **"Function" dùng để chuyển đổi từ kiểu này sang kiểu khác.**

---

# 🏷 **2️⃣ BiFunction<T, U, R> - Chuyển đổi hai giá trị**
- **Khi nào dùng?** Khi cần xử lý hai đầu vào và trả về một kết quả.
- **Ví dụ thực tế:** Cộng hai số nguyên.

### 📌 **Ví dụ**
```java
import java.util.function.BiFunction;

public class BiFunctionExample {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("5 + 3 = " + add.apply(5, 3)); // Output: 8
    }
}
```

🔹 **Cách nhớ:**
- `BiFunction<T, U, R>` = *Input `T`, `U` → Output `R`*
- **"Bi" nghĩa là hai tham số, dùng khi cần hai giá trị đầu vào.**

---

# 🏷 **3️⃣ Consumer<T> - Thực hiện hành động nhưng không trả về**
- **Khi nào dùng?** Khi bạn cần thực hiện một hành động nhưng không cần trả về kết quả.
- **Ví dụ thực tế:** In một tin nhắn ra màn hình.

### 📌 **Ví dụ**
```java
import java.util.function.Consumer;

public class ConsumerExample {
    public static void main(String[] args) {
        Consumer<String> printMessage = message -> System.out.println("Message: " + message);
        printMessage.accept("Hello, Java!");
    }
}
```

🔹 **Cách nhớ:**
- `Consumer<T>` = *Nhận vào `T`, nhưng không trả về gì (`void`).*
- **"Consumer" = tiêu thụ, nghĩa là xử lý dữ liệu nhưng không trả về giá trị.**

---

# 🏷 **4️⃣ BiConsumer<T, U> - Nhận hai giá trị và thực hiện hành động**
- **Khi nào dùng?** Khi bạn cần thao tác trên hai đầu vào nhưng không cần trả về kết quả.
- **Ví dụ thực tế:** In hai tham số.

### 📌 **Ví dụ**
```java
import java.util.function.BiConsumer;

public class BiConsumerExample {
    public static void main(String[] args) {
        BiConsumer<String, Integer> printPerson = (name, age) ->
                System.out.println(name + " is " + age + " years old.");
        
        printPerson.accept("John", 30); // Output: John is 30 years old.
    }
}
```

🔹 **Cách nhớ:**
- `BiConsumer<T, U>` = *Nhận vào `T`, `U`, không trả về gì.*
- **"BiConsumer" = hai tham số đầu vào và không trả về gì.**

---

# 🏷 **5️⃣ Supplier<T> - Không nhận đầu vào, chỉ trả về giá trị**
- **Khi nào dùng?** Khi bạn cần một giá trị nhưng không có tham số đầu vào.
- **Ví dụ thực tế:** Sinh số ngẫu nhiên.

### 📌 **Ví dụ**
```java
import java.util.function.Supplier;
import java.util.Random;

public class SupplierExample {
    public static void main(String[] args) {
        Supplier<Integer> randomNumber = () -> new Random().nextInt(100);
        System.out.println("Random Number: " + randomNumber.get());
    }
}
```

🔹 **Cách nhớ:**
- `Supplier<T>` = *Không nhận vào gì, chỉ trả về `T`.*
- **"Supplier" = cung cấp giá trị.**

---

# 🏷 **6️⃣ Predicate<T> - Kiểm tra điều kiện, trả về boolean**
- **Khi nào dùng?** Khi bạn cần kiểm tra điều kiện đúng/sai.
- **Ví dụ thực tế:** Kiểm tra số chẵn.

### 📌 **Ví dụ**
```java
import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args) {
        Predicate<Integer> isEven = num -> num % 2 == 0;
        System.out.println("Is 10 even? " + isEven.test(10)); // Output: true
    }
}
```

🔹 **Cách nhớ:**
- `Predicate<T>` = *Nhận `T`, trả về `boolean`.*
- **"Predicate" = kiểm tra điều kiện, kết quả đúng/sai.**

---

# 🏷 **7️⃣ UnaryOperator<T> - Nhận và trả về cùng một kiểu**
- **Khi nào dùng?** Khi bạn cần thực hiện một phép toán trên một giá trị và trả về cùng kiểu.
- **Ví dụ thực tế:** Nhân đôi một số.

### 📌 **Ví dụ**
```java
import java.util.function.UnaryOperator;

public class UnaryOperatorExample {
    public static void main(String[] args) {
        UnaryOperator<Integer> doubleValue = num -> num * 2;
        System.out.println("Double of 5: " + doubleValue.apply(5)); // Output: 10
    }
}
```

🔹 **Cách nhớ:**
- `UnaryOperator<T>` = *Nhận `T`, trả về `T` cùng kiểu.*
- **"Unary" = một tham số vào, kết quả cùng kiểu.**

---

# 📌 **Khi nào dùng cái nào?**
| Functional Interface | Khi nào dùng? |
|----------------------|--------------|
| `Function<T, R>` | Khi muốn chuyển đổi một giá trị thành kiểu khác. |
| `BiFunction<T, U, R>` | Khi muốn xử lý hai giá trị và trả về kết quả. |
| `Consumer<T>` | Khi chỉ cần thực hiện hành động mà không trả về gì. |
| `BiConsumer<T, U>` | Khi có hai giá trị đầu vào nhưng không cần kết quả. |
| `Supplier<T>` | Khi muốn tạo giá trị mà không cần đầu vào. |
| `Predicate<T>` | Khi cần kiểm tra điều kiện đúng/sai. |
| `UnaryOperator<T>` | Khi muốn biến đổi một giá trị nhưng cùng kiểu. |

---

## ✅ **Tóm lại**
- Java cung cấp nhiều Functional Interface chuẩn để tối ưu code.
- Lambda giúp sử dụng chúng một cách ngắn gọn.
- Dùng **Predicate** để kiểm tra điều kiện, **Function** để chuyển đổi, **Consumer** để thực hiện hành động, **Supplier** để sinh giá trị.

🔥 **Giờ bạn có thể chọn đúng Functional Interface trong mọi tình huống rồi!** 🚀