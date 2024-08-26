### Methods and Encapsulation trong Java

#### **1. Tạo và Sử dụng Methods**

**a. Tạo Methods và Constructors với Các Tham Số và Giá Trị Trả Về**

- **Methods**: Một method trong Java là một khối mã lệnh thực hiện một nhiệm vụ cụ thể. Methods được sử dụng để thực hiện các thao tác, và chúng có thể nhận các tham số đầu vào (arguments) và trả về một kết quả.

  - **Cú pháp của một Method**:
    ```java
    returnType methodName(parameters) {
        // method body (nội dung của method)
    }
    ```

    - **Return Type (Kiểu trả về)**: Xác định kiểu dữ liệu mà method sẽ trả về. Nếu method không trả về bất cứ giá trị nào, kiểu trả về là `void`.
    - **Method Name (Tên của method)**: Tên của method, được sử dụng để gọi method đó.
    - **Parameters (Tham số)**: Các giá trị đầu vào được truyền vào method. Các tham số này là tùy chọn, và một method có thể có không có tham số hoặc có nhiều tham số.

  - **Ví dụ**:
    ```java
    public int add(int a, int b) {
        return a + b;
    }
    ```

  - **Constructors**: Một constructor là một loại method đặc biệt được sử dụng để khởi tạo đối tượng. Constructors không có kiểu trả về, kể cả `void`, và tên của nó phải trùng với tên của lớp.

    - **Ví dụ**:
      ```java
      public class MyClass {
          int x;
          public MyClass(int val) { // Constructor
              x = val;
          }
      }
      ```

**b. Tạo và Gọi Các Method Được Overload**

- **Method Overloading**: Trong Java, overloading method cho phép bạn định nghĩa nhiều method cùng tên nhưng có danh sách tham số khác nhau (về số lượng, kiểu, hoặc thứ tự của các tham số).

  - **Ví dụ**:
    ```java
    public class MathOperations {
        // Các method được overload
        public int multiply(int a, int b) {
            return a * b;
        }

        public double multiply(double a, double b) {
            return a * b;
        }

        public int multiply(int a, int b, int c) {
            return a * b * c;
        }
    }
    ```

  - **Gọi method**:
    ```java
    MathOperations math = new MathOperations();
    int result1 = math.multiply(5, 10);
    double result2 = math.multiply(5.5, 10.0);
    int result3 = math.multiply(2, 3, 4);
    ```

**c. Áp Dụng Từ Khóa `static` cho Methods và Fields**

- **Static Methods và Fields**:
  - **Static Fields**: Các trường tĩnh (static) được chia sẻ giữa tất cả các đối tượng của một lớp. Chỉ có một bản sao của trường này bất kể có bao nhiêu đối tượng được tạo ra.
  - **Static Methods**: Các method tĩnh thuộc về lớp thay vì bất kỳ đối tượng cụ thể nào. Các method này có thể được gọi mà không cần tạo một đối tượng của lớp đó.

  - **Ví dụ**:
    ```java
    public class MathUtils {
        public static final double PI = 3.14159; // Trường static

        public static int add(int a, int b) { // Method static
            return a + b;
        }
    }
    ```

  - **Gọi method**:
    ```java
    int sum = MathUtils.add(5, 10);
    double piValue = MathUtils.PI;
    ```

#### **2. Áp Dụng Tính Đóng Gói (Encapsulation)**

**a. Áp Dụng Các Access Modifiers**

- **Access Modifiers (Bộ điều khiển truy cập)**: Các bộ điều khiển truy cập kiểm soát khả năng hiển thị và truy cập của các lớp, method và trường. Các bộ điều khiển truy cập chính là:

  - **`private`**: Thành viên chỉ có thể truy cập trong cùng một lớp.
  - **`default`** (không có modifier): Thành viên có thể truy cập trong cùng một gói (package).
  - **`protected`**: Thành viên có thể truy cập trong cùng một gói và bởi các lớp con.
  - **`public`**: Thành viên có thể truy cập từ bất kỳ lớp nào.

  - **Ví dụ**:
    ```java
    public class Person {
        private String name;  // Truy cập private
        int age;              // Truy cập default
        protected String gender; // Truy cập protected
        public String address;   // Truy cập public

        public String getName() { // Getter public cho trường private
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
    ```

**b. Áp Dụng Các Nguyên Tắc Đóng Gói cho Một Lớp**

- **Encapsulation (Đóng gói)**: Là một nguyên tắc trong lập trình hướng đối tượng giúp hạn chế truy cập trực tiếp vào dữ liệu và method của một đối tượng, đảm bảo rằng chỉ có các method cụ thể mới có thể thay đổi hoặc truy xuất dữ liệu. Điều này thường được thực hiện bằng cách:

  - Khai báo các trường là `private`.
  - Cung cấp các method getter và setter `public` để truy cập và cập nhật giá trị của các trường `private`.

  - **Ví dụ**:
    ```java
    public class Employee {
        // Các trường private
        private int id;
        private String name;

        // Constructor public
        public Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        // Getter cho id
        public int getId() {
            return id;
        }

        // Setter cho id
        public void setId(int id) {
            this.id = id;
        }

        // Getter cho name
        public String getName() {
            return name;
        }

        // Setter cho name
        public void setName(String name) {
            this.name = name;
        }
    }
    ```

  - **Lợi ích của Encapsulation**:
    - **Kiểm soát (Control)**: Đóng gói cung cấp khả năng kiểm soát dữ liệu bằng cách chỉ cho phép thay đổi thông qua các method đã định nghĩa.
    - **Linh hoạt (Flexibility)**: Việc triển khai bên trong của một lớp có thể thay đổi mà không ảnh hưởng đến các phần khác của chương trình.
    - **Bảo mật (Security)**: Đóng gói giúp bảo vệ tính toàn vẹn của dữ liệu bằng cách ngăn chặn truy cập trái phép.

### Tóm tắt
- **Methods** cho phép bạn đóng gói chức năng và thực hiện các thao tác. Overloading cho phép bạn linh hoạt với các loại hoặc số lượng đầu vào khác nhau.
- **Static** methods và fields thuộc về lớp thay vì các đối tượng cụ thể.
- **Encapsulation (Đóng gói)** bao gồm việc sử dụng các bộ điều khiển truy cập và các method getter/setter để bảo vệ và kiểm soát truy cập vào dữ liệu của một đối tượng, đảm bảo rằng trạng thái bên trong của đối tượng được quản lý một cách có kiểm soát.