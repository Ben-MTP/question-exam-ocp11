Khi ôn tập chủ điểm "Programming Abstractly Through Interfaces" cho kỳ thi OCP Java 11, có một số điểm chính cần nắm rõ để làm bài tốt:

### 1. **Hiểu rõ về `List` Interface và `ArrayList` Class**
   - **Interface vs. Implementation:**
     - Hiểu được `List` là một interface, trong khi `ArrayList` là một trong những implementation cụ thể của `List`.
     - Nắm rõ cách sử dụng `List` như một kiểu tham chiếu để tạo tính linh hoạt trong việc thay đổi implementation mà không cần sửa đổi mã nguồn sử dụng `List`.
   
   - **Các Phương Thức Quan Trọng:**
     - `add(E e)`, `get(int index)`, `remove(int index)`, `size()`, `contains(Object o)`.
     - Hiểu cách hoạt động của các phương thức này trong `ArrayList` và các tình huống sử dụng thực tế.
   
   - **Performance Considerations:**
     - Nắm rõ hiệu suất của `ArrayList` đối với các thao tác khác nhau, như tìm kiếm, chèn, và xóa phần tử. Hiểu sự khác biệt so với các lớp khác như `LinkedList`.

### 2. **Khai báo và Sử dụng Lambda Expressions**
   - **Cú pháp Lambda Expressions:**
     - Nắm rõ cú pháp cơ bản của lambda expressions, bao gồm cách viết và cách sử dụng chúng trong các tình huống khác nhau.
     - Hiểu các quy tắc đơn giản hoá cú pháp, như việc có thể bỏ dấu ngoặc đơn nếu chỉ có một tham số và bỏ dấu ngoặc nhọn nếu chỉ có một biểu thức trong thân hàm.
   
   - **Functional Interfaces:**
     - Hiểu rõ về functional interfaces (ví dụ: `Runnable`, `Comparator`, `Function`, `Predicate`) và cách lambda expressions có thể được sử dụng để triển khai chúng.
     - Nhận biết các tình huống sử dụng lambda để thay thế anonymous classes.

   - **Streams API và Lambda:**
     - Hiểu cách lambda expressions có thể kết hợp với Streams API để xử lý dữ liệu một cách linh hoạt và hiệu quả.
     - Nắm bắt các phương thức như `filter()`, `map()`, `forEach()`, và các phương thức liên quan đến Streams.

### 3. **Áp dụng Thực Tế và Bẫy Thường Gặp**
   - **Hiểu và Áp dụng Trong Thực Tế:**
     - Biết cách áp dụng những kiến thức này trong các tình huống thực tế, đặc biệt là khi làm việc với collections và streams.
   
   - **Bẫy Thường Gặp:**
     - Cẩn thận với các chi tiết như casting, boxing/unboxing khi sử dụng lambda expressions.
     - Hiểu rõ các lỗi biên dịch phổ biến khi sử dụng `List` với các generic types và khi sử dụng lambda expressions với functional interfaces.

### Tóm lại:
- Thành thạo về sự khác biệt giữa interface và implementation trong Java, đặc biệt là `List` và `ArrayList`.
- Sử dụng thành thạo lambda expressions và hiểu rõ các functional interfaces trong Java.
- Cẩn trọng với các bẫy trong cú pháp và logic khi làm bài kiểm tra.