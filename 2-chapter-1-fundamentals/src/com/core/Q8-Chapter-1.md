Which statements about functional interfaces are true? (Choose all that apply.)
A. A functional interface can contain default and private methods.
B. A functional interface can be defined by a class or interface.
C. Abstract methods with signatures that are contained in public methods of java.lang.Object do
not count toward the abstract method count for a functional interface.
D. A functional interface cannot contain static or private static methods.
E. A functional interface contains at least one abstract method.
F. A functional interface must be marked with the @FunctionalInterface annotation.

Để chọn đáp án đúng cho câu hỏi về **functional interfaces** trong Java, chúng ta cần hiểu rõ định nghĩa và các đặc điểm của chúng. Hãy phân tích từng lựa chọn:

### A. **A functional interface can contain default and private methods.**
- **Đúng**. Functional interfaces có thể chứa các **default** và **private** methods bên cạnh phương thức abstract duy nhất. Điều này giúp functional interface có thể chứa logic hỗ trợ mà không ảnh hưởng đến tính chất chỉ có một phương thức abstract của nó.

### B. **A functional interface can be defined by a class or interface.**
- **Sai**. Functional interfaces chỉ có thể được định nghĩa bằng **interface**, không phải **class**. Một functional interface là một interface có chính xác một phương thức abstract, không phải một lớp.

### C. **Abstract methods with signatures that are contained in public methods of java.lang.Object do not count toward the abstract method count for a functional interface.**
- **Đúng**. Phương thức từ **java.lang.Object** (như `equals()`, `hashCode()`, và `toString()`) không được tính vào số lượng phương thức abstract của một functional interface. Điều này có nghĩa là một interface vẫn có thể là functional interface ngay cả khi nó khai báo những phương thức này.

### D. **A functional interface cannot contain static or private static methods.**
- **Sai**. Một functional interface **có thể** chứa **static** hoặc **private static** methods. Điều này không vi phạm định nghĩa của functional interface vì chỉ cần một phương thức abstract duy nhất, và các phương thức `static` hoặc `private static` không liên quan đến việc triển khai phương thức abstract.

### E. **A functional interface contains at least one abstract method.**
- **Đúng**. Định nghĩa cơ bản của một functional interface là nó phải chứa **chính xác một phương thức abstract**. Đây là điều kiện bắt buộc.

### F. **A functional interface must be marked with the @FunctionalInterface annotation.**
- **Sai**. Annotations `@FunctionalInterface` **không bắt buộc** để đánh dấu một functional interface, mặc dù việc sử dụng nó giúp compiler kiểm tra và đảm bảo rằng interface thực sự chỉ có một phương thức abstract. Functional interfaces không cần phải có annotation này để hoạt động.

### Tổng kết:
Các đáp án đúng là:
- **A. A functional interface can contain default and private methods.**
- **C. Abstract methods with signatures that are contained in public methods of java.lang.Object do not count toward the abstract method count for a functional interface.**
- **E. A functional interface contains at least one abstract method.**