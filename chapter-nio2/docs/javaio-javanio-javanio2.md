## Câu hỏi:

Tôi đang thấy khó phân biệt giữa các khái niệm Java IO, Java NIO, Java NIO2. Hãy giải thích và phân biệt kỹ giúp tôi về các khai niệm này, chúng là gì, giống/khác nhau như thế nào? Khi nào thì dùng cái nào, trường hợp nào thì nên ưu tiên sử dụng cái khác hơn. Hãy lấy ví dụ minh họa một cách chi tiết nhất

### **1. Tổng quan về Java IO, Java NIO, và Java NIO.2**

#### **1.1. Java IO (Input/Output)**
- **Giới thiệu:** Java IO (từ Java 1.0) là API cơ bản để xử lý đầu vào/đầu ra trong Java. Nó tập trung vào việc xử lý byte hoặc ký tự theo cách tuần tự và đồng bộ.
- **Đặc điểm chính:**
    - **Luồng (Streams):** Xử lý dữ liệu dưới dạng luồng tuần tự (`InputStream`, `OutputStream`, `Reader`, `Writer`).
    - **Blocking IO:** Mỗi thao tác đọc/ghi đều chặn (blocking) cho đến khi hoàn tất.
    - **Đơn giản và trực quan:** API dễ hiểu, nhưng không phù hợp với các hệ thống lớn hoặc đa luồng.

#### **1.2. Java NIO (New IO)**
- **Giới thiệu:** Java NIO (từ Java 1.4) là một API hiện đại hơn, hỗ trợ thao tác I/O không đồng bộ (non-blocking) và cải thiện hiệu suất khi làm việc với hệ thống file và mạng.
- **Đặc điểm chính:**
    - **Buffers:** Dữ liệu được lưu trong bộ nhớ đệm (`Buffer`) thay vì luồng.
    - **Non-blocking IO:** Các thao tác I/O không chặn luồng, giúp tăng hiệu suất trong môi trường đa luồng.
    - **Selectors:** Cho phép một luồng giám sát nhiều kênh (channels) để phát hiện các sự kiện đọc/ghi.
    - **Channels:** Tương tự luồng nhưng hiệu quả hơn và linh hoạt hơn.

#### **1.3. Java NIO.2 (Enhanced NIO)**
- **Giới thiệu:** Java NIO.2 (từ Java 7) bổ sung nhiều tính năng mới cho NIO, đặc biệt là khả năng thao tác file và thư mục dễ dàng hơn.
- **Đặc điểm chính:**
    - **`Path`, `Paths`, và `Files`:** API mới để thao tác file và thư mục thay thế `File`.
    - **Asynchronous IO:** Thao tác không đồng bộ với `AsynchronousFileChannel` và `CompletionService`.
    - **File Watching:** Theo dõi các thay đổi trong hệ thống file qua `WatchService`.

---

### **2. So sánh giữa Java IO, NIO, và NIO.2**

| **Tiêu chí**              | **Java IO**                          | **Java NIO**                                  | **Java NIO.2**                            |
|---------------------------|---------------------------------------|-----------------------------------------------|-------------------------------------------|
| **Mô hình xử lý**         | Blocking, tuần tự                   | Non-blocking, dựa trên buffer                 | Non-blocking, nhiều tính năng file system |
| **Dữ liệu xử lý**          | Luồng (`Streams`)                    | Bộ đệm (`Buffers`)                           | Bộ đệm (`Buffers`) và file system         |
| **Hiệu suất**             | Chậm khi xử lý dữ liệu lớn hoặc đa luồng | Tốt hơn nhờ sử dụng buffer và non-blocking    | Tối ưu hơn nữa với các API file và async  |
| **Thao tác file**         | `File` class                        | Hạn chế, không mạnh cho file                 | Mạnh với `Path`, `Files`, và `WatchService` |
| **Đồng bộ hóa**           | Đồng bộ                              | Không đồng bộ                                | Không đồng bộ                            |
| **Độ phức tạp**           | Dễ hiểu                              | Khó hơn do sử dụng `Buffer` và `Selector`    | Trung bình, dễ hơn NIO                   |

---

### **3. Khi nào nên dùng API nào?**

#### **3.1. Sử dụng Java IO**
- Khi ứng dụng đơn giản, chỉ cần xử lý tuần tự và không yêu cầu hiệu suất cao.
- Ví dụ: Đọc/ghi file nhỏ, xử lý dữ liệu nhập xuất qua console.

#### **3.2. Sử dụng Java NIO**
- Khi cần hiệu suất cao trong hệ thống xử lý nhiều kết nối đồng thời (như máy chủ web, server socket).
- Khi cần thao tác buffer và các kênh không đồng bộ.

#### **3.3. Sử dụng Java NIO.2**
- Khi làm việc với hệ thống file phức tạp hoặc cần xử lý file theo cách hiện đại hơn (sao chép, di chuyển, kiểm tra file...).
- Khi cần xử lý không đồng bộ và giám sát thay đổi file.

---

### **4. Ví dụ minh họa**

#### **4.1. Java IO: Đọc file**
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

#### **4.2. Java NIO: Sử dụng Buffer và Channel**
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

#### **4.3. Java NIO.2: Sử dụng `Files` và `Path`**
```java
import java.nio.file.*;
import java.io.IOException;

public class JavaNIO2Example {
    public static void main(String[] args) {
        Path filePath = Paths.get("example.txt");

        try {
            // Đọc toàn bộ file
            Files.lines(filePath).forEach(System.out::println);

            // Kiểm tra file tồn tại
            if (Files.exists(filePath)) {
                System.out.println("File exists");
            }

            // Sao chép file
            Path targetPath = Paths.get("copy_example.txt");
            Files.copy(filePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File copied");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

---

### **5. Kết luận**

| **Sử dụng**                | **Ưu tiên API**                              |
|----------------------------|-----------------------------------------------|
| Xử lý nhập/xuất đơn giản    | Java IO (`BufferedReader`, `BufferedWriter`) |
| Xử lý đồng thời, hiệu suất  | Java NIO (`Channel`, `Selector`)            |
| Làm việc với file hiện đại  | Java NIO.2 (`Path`, `Files`)                |

### **Lời khuyên:**
1. Học `Java NIO.2` vì đây là API hiện đại và dễ sử dụng hơn nhiều so với `Java NIO`.
2. Chỉ dùng `Java NIO` khi thực sự cần hiệu suất cao và thao tác mạng phức tạp.
3. Tiếp tục sử dụng `Java IO` cho các ứng dụng nhỏ và đơn giản.