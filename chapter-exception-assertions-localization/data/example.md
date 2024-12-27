## **Java OCP 11: Chapter 16 - Exceptions, Assertions, and Localization**

### **1. Exception Handling and Assertions**

#### **1.1 Use the try-with-resources construct**

The `try-with-resources` construct is used to ensure that resources (like files, sockets, or streams) are automatically closed after use.

**Key points to remember:**
- Resources must implement the `AutoCloseable` interface.
- Resources declared in the `try` block are automatically closed, even if an exception occurs.

**Syntax Example:**
```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesExample {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("example.txt"))) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

**Lưu ý trong bài thi:**
- Multiple resources can be declared, separated by semicolons.
- Resources declared outside the `try` block are **not** closed automatically.
- Be cautious with nested try-with-resources blocks.

---

#### **1.2 Create and use custom exception classes**

Custom exceptions are used to provide meaningful error messages and encapsulate specific application logic.

**Steps to Create a Custom Exception:**
1. Extend `Exception` for checked exceptions or `RuntimeException` for unchecked exceptions.
2. Provide constructors for flexibility.

**Example:**
```java
class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

public class CustomExceptionExample {
    public static void main(String[] args) {
        try {
            validateInput(-1);
        } catch (InvalidInputException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }

    public static void validateInput(int number) throws InvalidInputException {
        if (number < 0) {
            throw new InvalidInputException("Input cannot be negative!");
        }
    }
}
```

**Lưu ý trong bài thi:**
- Understand the difference between checked and unchecked exceptions.
- Pay attention to proper exception chaining using `initCause()` or constructors.

---

#### **1.3 Test invariants by using assertions**

Assertions are used to test assumptions during development. They can be enabled or disabled at runtime and are not meant for production use.

**Syntax:**
```java
assert condition : message;
```

**Example:**
```java
public class AssertionsExample {
    public static void main(String[] args) {
        int number = -1;
        assert number > 0 : "Number must be positive";
        System.out.println("Number is: " + number);
    }
}
```

**Lưu ý trong bài thi:**
- Assertions should **not** replace exceptions for handling runtime errors.
- Use `-ea` to enable assertions during testing.
- Avoid side effects in assertion conditions.

---

### **2. Localization**

#### **2.1 Use the Locale class**

The `Locale` class represents a specific geographical, political, or cultural region. It is used for formatting and localization.

**Example:**
```java
import java.util.Locale;

public class LocaleExample {
    public static void main(String[] args) {
        Locale locale = new Locale("fr", "CA"); // French in Canada
        System.out.println(locale.getDisplayLanguage()); // Output: French
        System.out.println(locale.getDisplayCountry());  // Output: Canada
    }
}
```

**Lưu ý trong bài thi:**
- Know how to create `Locale` instances using constructors or factory methods (`Locale.forLanguageTag()`).
- Understand `Locale` constants like `Locale.US` or `Locale.FRANCE`.

---

#### **2.2 Use resource bundles**

Resource bundles are used to manage locale-specific resources like messages or labels.

**Example:**
```java
import java.util.Locale;
import java.util.ResourceBundle;

public class ResourceBundleExample {
    public static void main(String[] args) {
        Locale locale = new Locale("en", "US");
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
        System.out.println(bundle.getString("greeting")); // Output depends on properties file
    }
}
```

**File: messages_en_US.properties**
```
greeting=Hello
```

**Lưu ý trong bài thi:**
- Understand fallback mechanisms for resource bundles.
- Be familiar with property file formats and key-value pairs.

---

#### **2.3 Format messages, dates, and numbers with Java**

Java provides APIs for formatting messages, dates, and numbers.

1. **Messages:**
   Use `MessageFormat` to format messages with placeholders.
   ```java
   import java.text.MessageFormat;

   public class MessageFormatExample {
       public static void main(String[] args) {
           String pattern = "Hello {0}, today is {1}.";
           Object[] params = {"John", "Monday"};
           System.out.println(MessageFormat.format(pattern, params));
       }
   }
   ```

2. **Dates and Times:**
   Use `DateTimeFormatter` for formatting dates and times.
   ```java
   import java.time.LocalDateTime;
   import java.time.format.DateTimeFormatter;

   public class DateTimeFormatterExample {
       public static void main(String[] args) {
           LocalDateTime now = LocalDateTime.now();
           DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
           System.out.println(now.format(formatter));
       }
   }
   ```

3. **Numbers:**
   Use `NumberFormat` for formatting numbers and currency.
   ```java
   import java.text.NumberFormat;
   import java.util.Locale;

   public class NumberFormatExample {
       public static void main(String[] args) {
           NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);
           System.out.println(currencyFormatter.format(12345.67)); // Output: $12,345.67
       }
   }
   ```

**Lưu ý trong bài thi:**
- Understand `MessageFormat` syntax, especially with indexed placeholders.
- Practice using different `DateTimeFormatter` patterns.
- Know how to customize `NumberFormat` for locale-specific formatting.

---

### **Conclusion**

Mastering the concepts of Exceptions, Assertions, and Localization is critical for OCP Java 11. Ensure you practice:
- Writing and using custom exceptions.
- Applying `try-with-resources` effectively.
- Utilizing `Locale`, `ResourceBundle`, and formatters for internationalization tasks.

These concepts are often tested with scenarios requiring a combination of understanding and application. Pay close attention to details like exception hierarchies, resource closing order, and localization fallbacks.