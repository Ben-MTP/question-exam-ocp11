Chapter 9	NIO.2
+ I/O (Fundamentals and NIO2)
 Use the Path interface to operate on file and directory paths
 Use the Files class to check, delete, copy or move a file or directory
 Use the Stream API with Files"
 
Trong chương 9 của kỳ thi OCP Java 11, chủ điểm về **NIO.2** (New I/O) rất quan trọng, đặc biệt là các thao tác liên quan đến file và thư mục trong Java. Dưới đây là giải thích chi tiết về các nội dung bạn cần nắm vững trong chương này:

### 1. **I/O (Fundamentals and NIO2)**
   - **NIO (New I/O)**, được giới thiệu từ Java 1.4 và được mở rộng trong Java 7 với **NIO.2**, cung cấp một cách tiếp cận mạnh mẽ và linh hoạt hơn để làm việc với các file và thư mục so với **I/O** cổ điển.
   - **NIO.2** giới thiệu nhiều cải tiến, đặc biệt là các API không đồng bộ, xử lý tốt hơn các tác vụ liên quan đến file, đồng thời cho phép làm việc với các hệ thống file hiện đại một cách dễ dàng hơn.

### 2. **Use the Path Interface to Operate on File and Directory Paths**
   - **`Path` Interface**: 
     - **`Path`** là một interface trong package `java.nio.file` và đại diện cho một đường dẫn trong hệ thống file. Nó có thể là đường dẫn tới một file hoặc một thư mục.
     - **`Path`** được xem là một đối tượng đại diện cho đường dẫn và có thể hoạt động trên nhiều hệ thống file khác nhau, giúp code của bạn linh hoạt hơn.
     - Một số phương thức quan trọng trong `Path`:
       - `getFileName()`: Lấy tên file hoặc thư mục từ đường dẫn.
       - `getParent()`: Lấy đường dẫn của thư mục cha.
       - `getRoot()`: Lấy đường dẫn root (gốc) của hệ thống file.
       - `toAbsolutePath()`: Chuyển đổi đường dẫn tương đối thành đường dẫn tuyệt đối.
       - `normalize()`: Chuẩn hóa đường dẫn, loại bỏ các phần thừa như `.` hay `..`.

   - **Ví dụ sử dụng `Path`**:
     ```java
     Path path = Paths.get("folder/subfolder/file.txt");
     System.out.println("File Name: " + path.getFileName());
     System.out.println("Parent Path: " + path.getParent());
     System.out.println("Root: " + path.getRoot());
     ```

### 3. **Use the Files Class to Check, Delete, Copy, or Move a File or Directory**
   - **`Files` Class**:
     - `Files` là một lớp tiện ích (utility class) trong package `java.nio.file`, cung cấp các phương thức tĩnh (static methods) để thao tác trên file và thư mục.
     - Một số phương thức quan trọng trong `Files`:
       - **`exists(Path)`**: Kiểm tra xem file hoặc thư mục có tồn tại hay không.
       - **`delete(Path)`**: Xóa file hoặc thư mục.
       - **`copy(Path, Path, CopyOption...)`**: Sao chép file hoặc thư mục từ vị trí này sang vị trí khác.
       - **`move(Path, Path, CopyOption...)`**: Di chuyển hoặc đổi tên file hoặc thư mục.

   - **Ví dụ sử dụng `Files`**:
     ```java
     Path sourcePath = Paths.get("source.txt");
     Path targetPath = Paths.get("target.txt");

     // Kiểm tra sự tồn tại của file
     if (Files.exists(sourcePath)) {
         // Sao chép file
         Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
     }

     // Di chuyển file
     Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
     ```

### 4. **Use the Stream API with Files**
   - **Stream API**:
     - Stream API trong Java được sử dụng để thao tác với các chuỗi dữ liệu. `Files` class cung cấp nhiều phương thức để tạo Stream từ file hoặc thư mục.
   - **Một số ví dụ về việc sử dụng Stream API với Files**:
     - **`Files.lines(Path)`**: Đọc các dòng từ một file thành một `Stream<String>`.
     - **`Files.list(Path)`**: Liệt kê các file và thư mục con trong một thư mục thành một `Stream<Path>`.
     - **`Files.walk(Path)`**: Đi bộ qua cây thư mục, tạo một `Stream<Path>` với tất cả các file và thư mục con trong thư mục gốc.

   - **Ví dụ sử dụng Stream API với Files**:
     ```java
     Path dirPath = Paths.get("folder");

     // Liệt kê tất cả các file và thư mục con
     try (Stream<Path> paths = Files.list(dirPath)) {
         paths.forEach(System.out::println);
     }

     // Đọc các dòng từ một file
     try (Stream<String> lines = Files.lines(Paths.get("file.txt"))) {
         lines.forEach(System.out::println);
     }
     ```

### Tổng Kết
Trong chương này, bạn cần nắm vững cách làm việc với đường dẫn file (`Path`), sử dụng các phương thức từ `Files` class để kiểm tra, xóa, sao chép và di chuyển file hoặc thư mục. Ngoài ra, việc kết hợp Stream API với `Files` để xử lý các file và thư mục một cách hiệu quả cũng là một nội dung quan trọng.