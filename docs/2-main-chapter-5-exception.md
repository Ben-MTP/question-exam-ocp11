### Chapter 5: Exceptions, Assertions, and Localization

#### 1. **Exception Handling and Assertions**

##### a. **Use the try-with-resources Construct**

- **Khái niệm**: `try-with-resources` là một tính năng của Java giúp tự động đóng các tài nguyên (như file, database connections, v.v.) sau khi chúng được sử dụng. Tài nguyên trong ngữ cảnh này là các đối tượng triển khai giao diện `AutoCloseable`.

- **Cách sử dụng**: Khi bạn sử dụng `try-with-resources`, bạn không cần phải viết mã để đóng các tài nguyên, giúp tránh rò rỉ tài nguyên (resource leaks).

**Ví dụ:**

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesExample {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("test.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

**Giải thích:**
- `BufferedReader` được mở và tự động đóng sau khi khối `try` kết thúc. Điều này giúp bạn tránh việc quên đóng tài nguyên, gây ra rò rỉ tài nguyên.

##### b. **Create and Use Custom Exception Classes**

- **Khái niệm**: Trong Java, bạn có thể tạo các ngoại lệ tùy chỉnh (custom exceptions) bằng cách mở rộng lớp `Exception` hoặc `RuntimeException`. Các ngoại lệ tùy chỉnh giúp bạn mô tả rõ ràng hơn các lỗi có thể xảy ra trong chương trình.

- **Cách sử dụng**: Bạn nên sử dụng ngoại lệ tùy chỉnh khi muốn mô tả một tình huống lỗi cụ thể không được xử lý đầy đủ bởi các ngoại lệ có sẵn trong Java.

**Ví dụ:**

```java
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class CustomExceptionExample {
    public static void main(String[] args) {
        try {
            checkAge(15);
        } catch (InvalidAgeException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or older.");
        }
    }
}
```

**Giải thích:**
- `InvalidAgeException` là một ngoại lệ tùy chỉnh được tạo ra để xử lý tình huống khi độ tuổi dưới 18.

##### c. **Test Invariants by Using Assertions**

- **Khái niệm**: `assert` trong Java được sử dụng để kiểm tra các điều kiện mà bạn tin rằng phải luôn đúng tại một điểm nào đó trong chương trình. Nếu điều kiện không đúng, chương trình sẽ ném ra một `AssertionError`.

- **Cách sử dụng**: Assertion thường được dùng trong quá trình phát triển và thử nghiệm để đảm bảo rằng mã của bạn hoạt động đúng như mong đợi.

**Ví dụ:**

```java
public class AssertionExample {
    public static void main(String[] args) {
        int age = -5;
        assert age >= 0 : "Age cannot be negative";
        System.out.println("Age is " + age);
    }
}
```

**Giải thích:**
- Ở ví dụ trên, nếu giá trị của `age` nhỏ hơn 0, thì một `AssertionError` sẽ được ném ra với thông báo "Age cannot be negative".

#### 2. **Localization**

##### a. **Use the Locale Class**

- **Khái niệm**: `Locale` là một lớp trong Java đại diện cho một khu vực địa lý cụ thể, bao gồm ngôn ngữ và quốc gia. `Locale` thường được sử dụng trong việc định dạng và hiển thị nội dung theo ngôn ngữ và chuẩn của từng quốc gia.

- **Cách sử dụng**: Bạn có thể tạo một `Locale` bằng cách sử dụng ngôn ngữ và quốc gia, hoặc chỉ ngôn ngữ.

**Ví dụ:**

```java
import java.util.Locale;

public class LocaleExample {
    public static void main(String[] args) {
        Locale locale = new Locale("en", "US");
        System.out.println(locale.getDisplayLanguage()); // English
        System.out.println(locale.getDisplayCountry());  // United States
    }
}
```

**Giải thích:**
- `Locale` đại diện cho tiếng Anh ở Hoa Kỳ. `getDisplayLanguage()` trả về ngôn ngữ "English", và `getDisplayCountry()` trả về quốc gia "United States".

##### b. **Use Resource Bundles**

- **Khái niệm**: `ResourceBundle` là một cách để quản lý và truy xuất các tài nguyên (như chuỗi văn bản, thông báo, v.v.) tùy thuộc vào ngôn ngữ và quốc gia. Điều này giúp bạn tạo các ứng dụng đa ngôn ngữ.

- **Cách sử dụng**: Bạn cần tạo các file `properties` chứa các tài nguyên cho từng ngôn ngữ và quốc gia.

**Ví dụ:**

Giả sử bạn có hai file `MessagesBundle_en_US.properties` và `MessagesBundle_fr_FR.properties` với nội dung:

```
// MessagesBundle_en_US.properties
greeting=Hello

// MessagesBundle_fr_FR.properties
greeting=Bonjour
```

Và đoạn mã:

```java
import java.util.Locale;
import java.util.ResourceBundle;

public class ResourceBundleExample {
    public static void main(String[] args) {
        Locale usLocale = new Locale("en", "US");
        Locale frLocale = new Locale("fr", "FR");

        ResourceBundle usBundle = ResourceBundle.getBundle("MessagesBundle", usLocale);
        ResourceBundle frBundle = ResourceBundle.getBundle("MessagesBundle", frLocale);

        System.out.println(usBundle.getString("greeting")); // Hello
        System.out.println(frBundle.getString("greeting")); // Bonjour
    }
}
```

**Giải thích:**
- Ứng dụng sẽ hiển thị "Hello" nếu locale là `en_US` và "Bonjour" nếu locale là `fr_FR`.

##### c. **Format Messages, Dates, and Numbers with Java**

- **Khái niệm**: Java cung cấp các lớp như `MessageFormat`, `DateFormat`, và `NumberFormat` để định dạng thông điệp, ngày tháng và số theo cách phù hợp với từng `Locale`.

- **Cách sử dụng**: Sử dụng các lớp này giúp bạn hiển thị thông tin theo chuẩn của từng ngôn ngữ và quốc gia.

**Ví dụ về `DateFormat` và `NumberFormat`:**

```java
import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;

public class FormatExample {
    public static void main(String[] args) {
        Date currentDate = new Date();
        double amount = 123456.789;

        Locale usLocale = new Locale("en", "US");
        Locale frLocale = new Locale("fr", "FR");

        DateFormat dateFormatUS = DateFormat.getDateInstance(DateFormat.LONG, usLocale);
        DateFormat dateFormatFR = DateFormat.getDateInstance(DateFormat.LONG, frLocale);

        NumberFormat numberFormatUS = NumberFormat.getCurrencyInstance(usLocale);
        NumberFormat numberFormatFR = NumberFormat.getCurrencyInstance(frLocale);

        System.out.println("US Date: " + dateFormatUS.format(currentDate));
        System.out.println("FR Date: " + dateFormatFR.format(currentDate));

        System.out.println("US Amount: " + numberFormatUS.format(amount));
        System.out.println("FR Amount: " + numberFormatFR.format(amount));
    }
}
```

**Giải thích:**
- `DateFormat` định dạng ngày tháng theo cách chuẩn của từng quốc gia.
- `NumberFormat` định dạng số và tiền tệ theo cách chuẩn của từng quốc gia.

### Tóm tắt
Trong chương này, bạn đã học về cách xử lý ngoại lệ, sử dụng `assertion` để kiểm tra tính đúng đắn của chương trình, và làm thế nào để quốc tế hóa ứng dụng của bạn bằng cách sử dụng `Locale`, `ResourceBundle`, và các lớp định dạng khác. Việc hiểu rõ những chủ đề này sẽ giúp bạn viết code an toàn và dễ bảo trì, đồng thời đảm bảo ứng dụng của bạn có thể hỗ trợ nhiều ngôn ngữ và khu vực khác nhau.