**Chapter 10: Exceptions** trong chương trình OCP Java 11 giúp bạn hiểu cách xử lý các tình huống bất thường trong chương trình Java thông qua việc sử dụng exceptions. Dưới đây là các core-concept chính và các ví dụ minh họa để làm rõ các khía cạnh này.

### 1. Handling Exceptions
#### a. **Advantages of Exception Handling**
- **Exception Handling:** Cơ chế xử lý ngoại lệ cho phép lập trình viên xử lý các lỗi trong quá trình thực thi một cách có kiểm soát, giúp chương trình không bị dừng đột ngột và cung cấp thông tin chi tiết về lỗi.
- **Advantages:**
  - **Separation of Error-Handling Code:** Giúp tách riêng mã xử lý lỗi ra khỏi logic chính của chương trình, làm cho mã dễ đọc và bảo trì hơn.
  - **Propagating Errors:** Các ngoại lệ có thể được ném (throw) lên các cấp cao hơn của chương trình, cho phép xử lý lỗi ở các lớp hoặc phương thức khác.
  - **Grouping Error Types:** Các loại lỗi khác nhau có thể được nhóm lại và xử lý theo các cách khác nhau.

#### b. **Checked, Unchecked Exceptions, and Errors**
- **Checked Exceptions:** Đây là những ngoại lệ được kiểm tra tại thời điểm biên dịch. Các ngoại lệ này buộc phải được xử lý (bằng try-catch hoặc khai báo throws). Ví dụ: `IOException`, `SQLException`.
  
- **Unchecked Exceptions:** Đây là những ngoại lệ không được kiểm tra tại thời điểm biên dịch, thường là lỗi lập trình và có thể tránh được. Chúng mở rộng từ `RuntimeException`. Ví dụ: `NullPointerException`, `ArrayIndexOutOfBoundsException`.

- **Errors:** Đây không phải là ngoại lệ mà là các vấn đề nghiêm trọng hơn xảy ra ở runtime mà ứng dụng không thể xử lý được, chẳng hạn như `OutOfMemoryError`, `StackOverflowError`. Chúng mở rộng từ `Error`.

**Ví dụ:**
```java
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        try {
            File file = new File("nonexistent.txt");
            FileReader fr = new FileReader(file); // This will throw a FileNotFoundException (Checked Exception)
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }

        // Unchecked exception (No need to catch it)
        int[] numbers = {1, 2, 3};
        System.out.println(numbers[5]); // This will throw ArrayIndexOutOfBoundsException
    }
}
```
**Explanation:** `FileNotFoundException` là checked exception và buộc phải được xử lý. `ArrayIndexOutOfBoundsException` là unchecked exception và không bắt buộc phải được xử lý. `Error` như `OutOfMemoryError` không nên được bắt lại vì chúng thường là những vấn đề không thể khắc phục trong chương trình.

### 2. Create try-catch Blocks and Determine How Exceptions Alter Program Flow
- **try-catch Block:** Khối `try-catch` được sử dụng để bắt và xử lý các ngoại lệ trong chương trình. Khi một ngoại lệ xảy ra trong khối `try`, điều khiển sẽ được chuyển đến khối `catch` tương ứng. Điều này thay đổi luồng điều khiển của chương trình.

**Ví dụ:**
```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = divide(10, 0); // This will throw ArithmeticException
            System.out.println("Result: " + result); // This line will not be executed
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } finally {
            System.out.println("Finally block executed.");
        }
        System.out.println("Program continues here...");
    }

    static int divide(int a, int b) {
        return a / b; // Division by zero
    }
}
```
**Explanation:** Ở đây, phép chia `10/0` trong phương thức `divide` sẽ ném `ArithmeticException`. Khi ngoại lệ xảy ra, dòng tiếp theo trong khối `try` sẽ không được thực hiện và điều khiển chuyển ngay đến khối `catch`. Khối `finally` sẽ luôn được thực hiện bất kể ngoại lệ có xảy ra hay không.

### 3. Create and Invoke a Method That Throws an Exception
- **Throws Clause:** Phương thức có thể khai báo rằng nó có thể ném một hoặc nhiều ngoại lệ bằng từ khóa `throws`. Điều này buộc người gọi phương thức phải xử lý ngoại lệ hoặc ném nó tiếp tục.

**Ví dụ:**
```java
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            readFile("nonexistent.txt");
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }
    }

    static void readFile(String fileName) throws IOException {
        if (fileName.equals("nonexistent.txt")) {
            throw new IOException("File does not exist."); // Throwing a checked exception
        }
        // Code to read file
    }
}
```
**Explanation:** Phương thức `readFile` khai báo rằng nó ném `IOException`. Khi gọi phương thức này, người gọi phải xử lý ngoại lệ bằng cách đặt nó trong khối `try-catch` hoặc ném tiếp ngoại lệ bằng từ khóa `throws` trong khai báo của phương thức gọi. Trong ví dụ này, ngoại lệ được bắt trong khối `catch` trong `main`.