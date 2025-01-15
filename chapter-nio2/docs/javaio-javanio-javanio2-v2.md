Java IO, Java NIO, và Java NIO.2 là các API được sử dụng để làm việc với luồng dữ liệu và hệ thống file trong Java. Dưới đây là sự phân biệt chi tiết về ba API này, các đặc điểm chính, và trường hợp sử dụng.

---

### **1. Java IO**
Java IO (Input/Output) là API cũ, ra đời từ JDK 1.0, hoạt động dựa trên các luồng dữ liệu (streams).

#### **Đặc điểm chính:**
- **Luồng (Streams):**  
  Dữ liệu được xử lý từng byte hoặc ký tự, nghĩa là nó đọc/ghi tuần tự.
- **Blocking I/O:**  
  Các luồng I/O bị chặn cho đến khi hoàn thành thao tác. Điều này có thể dẫn đến hiệu suất thấp khi xử lý nhiều kết nối hoặc dữ liệu lớn.
- **Đơn luồng:**  
  Mỗi thao tác đọc/ghi thường chỉ hoạt động trong một luồng duy nhất.
- **Dễ sử dụng:**  
  Cú pháp đơn giản, thích hợp cho các tác vụ I/O cơ bản.

#### **Ví dụ: Đọc dữ liệu từ file bằng Java IO**
```java
import java.io.*;

public class JavaIOExample {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("example.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

---

### **2. Java NIO**
Java NIO (New Input/Output) được giới thiệu trong JDK 1.4 nhằm cải thiện hiệu suất, đặc biệt là với các ứng dụng mạng và xử lý tệp lớn.

#### **Đặc điểm chính:**
- **Buffer-Oriented:**  
  Dữ liệu được lưu trữ trong `Buffer` trước khi xử lý, thay vì sử dụng streams.
- **Non-blocking I/O:**  
  Cho phép thực hiện các thao tác đọc/ghi không chặn. Điều này rất hiệu quả trong các ứng dụng yêu cầu xử lý đồng thời.
- **Selectors:**  
  Hỗ trợ nhiều kênh (channels) trong một luồng đơn.
- **Phức tạp hơn Java IO:**  
  Yêu cầu hiểu rõ cách làm việc với buffer, channel, và selector.

#### **Ví dụ: Đọc dữ liệu từ file bằng Java NIO**
```java
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class JavaNIOExample {
    public static void main(String[] args) {
        Path path = Path.of("example.txt");
        try (FileChannel channel = FileChannel.open(path, StandardOpenOption.READ)) {
            ByteBuffer buffer = ByteBuffer.allocate(1024);
            while (channel.read(buffer) > 0) {
                buffer.flip();
                while (buffer.hasRemaining()) {
                    System.out.print((char) buffer.get());
                }
                buffer.clear();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

---

### **3. Java NIO.2**
Java NIO.2 được giới thiệu trong JDK 7 để khắc phục những hạn chế của Java NIO ban đầu và cung cấp thêm các tính năng mạnh mẽ hơn.

#### **Đặc điểm chính:**
- **API mới cho file và thư mục:**  
  Gồm các lớp như `Path`, `Paths`, và `Files` giúp thao tác với hệ thống file dễ dàng hơn.
- **Tích hợp Stream API:**  
  Hỗ trợ `Stream` để xử lý dữ liệu file hoặc thư mục.
- **Cải tiến khả năng xử lý lỗi:**  
  Cung cấp ngoại lệ cụ thể hơn, ví dụ như `NoSuchFileException`.
- **Dễ sử dụng hơn Java NIO:**  
  Các thao tác phổ biến như copy, move, và delete được hỗ trợ bằng các phương thức tĩnh trong lớp `Files`.

#### **Ví dụ: Đọc dữ liệu từ file bằng Java NIO.2**
```java
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class JavaNIO2Example {
    public static void main(String[] args) {
        Path path = Path.of("example.txt");

        try (Stream<String> lines = Files.lines(path)) {
            lines.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

---

### **So sánh giữa Java IO, NIO, và NIO.2**

| **Đặc điểm**             | **Java IO**                 | **Java NIO**                      | **Java NIO.2**                   |
|--------------------------|-----------------------------|------------------------------------|-----------------------------------|
| **Kiến trúc**            | Stream-oriented            | Buffer-oriented                   | API hiện đại hơn, hỗ trợ Stream  |
| **Blocking/Non-blocking**| Blocking                   | Non-blocking                      | Blocking                         |
| **Đồng thời**            | Không hỗ trợ tốt           | Hỗ trợ tốt nhờ Selector            | Hỗ trợ cơ bản                    |
| **Đơn giản/Dễ sử dụng**  | Đơn giản                   | Phức tạp hơn                      | Dễ sử dụng hơn NIO              |
| **Xử lý file**           | Hạn chế                    | Phức tạp                          | Linh hoạt, mạnh mẽ               |
| **Hiệu suất**            | Thấp với ứng dụng lớn      | Cao, phù hợp xử lý dữ liệu lớn    | Cao, dễ sử dụng hơn NIO          |

---

### **Khi nào sử dụng cái nào?**
1. **Java IO:**
    - Dùng cho các ứng dụng nhỏ, đơn giản.
    - Thích hợp khi xử lý file nhỏ hoặc không yêu cầu đồng thời.
    - **Ví dụ:** Đọc/ghi file cấu hình nhỏ.

2. **Java NIO:**
    - Dùng cho các ứng dụng yêu cầu hiệu suất cao.
    - Thích hợp khi xử lý đồng thời nhiều kết nối (như server).
    - **Ví dụ:** Ứng dụng mạng, server xử lý HTTP.

3. **Java NIO.2:**
    - Dùng cho mọi ứng dụng hiện đại.
    - Thích hợp để làm việc với file và thư mục nhờ cú pháp dễ hiểu và tích hợp Stream API.
    - **Ví dụ:** Xây dựng hệ thống quản lý file, tìm kiếm file.

---

### **Tổng kết và lời khuyên**
- **Học Java IO trước:** Đây là nền tảng cơ bản, giúp hiểu cách xử lý luồng dữ liệu.
- **NIO phù hợp cho mạng và hiệu suất cao:** Nếu bạn đang làm việc với server hoặc dữ liệu lớn, hãy dùng NIO.
- **NIO.2 là tương lai:** Với các tính năng hiện đại và dễ sử dụng, NIO.2 là lựa chọn hàng đầu cho các ứng dụng xử lý file hoặc dữ liệu.