 Which of the following are valid lambda expressions? (Choose all that apply.)
A. (Wolf w, var c) -> 39
B. (final Camel c) -> {}
C. (a,b,c) -> {int b = 3; return 2;}
D. (x,y) -> new RuntimeException()
E. (var y) -> return 0;
F. () -> {float r}
G. (Cat a, b) -> {}


Hãy phân tích từng biểu thức lambda để xem biểu thức nào hợp lệ:

### A. **(Wolf w, var c) -> 39**
- **Sai**. Lambda không cho phép sử dụng các kiểu dữ liệu trộn lẫn, nghĩa là nếu một tham số sử dụng kiểu dữ liệu cụ thể (ví dụ `Wolf w`), thì tất cả các tham số phải có kiểu dữ liệu cụ thể hoặc sử dụng `var`. Ở đây, `Wolf w` và `var c` là không đồng nhất, nên đây là biểu thức không hợp lệ.

### B. **(final Camel c) -> {}**
- **Đúng**. Đây là một biểu thức lambda hợp lệ. Bạn có thể thêm từ khóa `final` vào tham số lambda. Phần thân của lambda là `{}` nghĩa là phương thức không làm gì, và nó hợp lệ.

### C. **(a,b,c) -> {int b = 3; return 2;}**
- **Sai**. Biểu thức này không hợp lệ vì biến `b` đã được khai báo là một tham số và không thể được khai báo lại trong thân lambda. Điều này gây ra lỗi biến trùng lặp.

### D. **(x,y) -> new RuntimeException()**
- **Đúng**. Đây là một biểu thức lambda hợp lệ. Lambda này có hai tham số (`x`, `y`) và trả về một đối tượng `RuntimeException`. Không có yêu cầu gì thêm nên nó hợp lệ.

### E. **(var y) -> return 0;**
- **Sai**. Khi sử dụng từ khóa `var` trong lambda, phần thân không được sử dụng từ khóa `return` khi không có dấu ngoặc nhọn `{}`. Nếu có sử dụng `return`, phần thân phải nằm trong dấu ngoặc nhọn `{}`. Cú pháp này không hợp lệ do lỗi cú pháp về `return`.

### F. **() -> {float r}**
- **Sai**. Biểu thức này không hợp lệ vì phần thân lambda `{float r}` không hợp lệ về cú pháp. Lambda cần có phần thân hợp lệ, chẳng hạn như khai báo và khởi tạo `r` hoặc thực hiện một số hành động.

### G. **(Cat a, b) -> {}**
- **Sai**. Đây là một biểu thức không hợp lệ vì kiểu dữ liệu `Cat` được khai báo cho tham số `a` nhưng không được khai báo cho tham số `b`. Khi có nhiều tham số, tất cả các tham số phải khai báo kiểu dữ liệu hoặc không khai báo kiểu dữ liệu, không thể chỉ khai báo kiểu cho một số tham số.

### Tổng kết:
Các đáp án đúng là:
- **B. (final Camel c) -> {}**
- **D. (x,y) -> new RuntimeException()**