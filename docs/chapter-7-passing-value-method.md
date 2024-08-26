### Passing Data among Methods trong Java

#### Java là một ngôn ngữ "pass-by-value"

Khi nói về cách truyền dữ liệu giữa các phương thức trong Java, điều quan trọng là hiểu rõ Java là một ngôn ngữ **"pass-by-value"**. Điều này có nghĩa là khi bạn truyền một biến vào một phương thức, Java sẽ tạo ra một bản sao của giá trị của biến đó và truyền bản sao này cho phương thức. Bất kỳ thay đổi nào bạn thực hiện trên bản sao này bên trong phương thức sẽ không ảnh hưởng đến biến gốc bên ngoài phương thức.

#### **Giải thích chi tiết**

**1. Truyền các biến kiểu nguyên thủy (Primitive Types):**

Khi bạn truyền một biến kiểu nguyên thủy (như `int`, `float`, `char`, `boolean`, v.v.) vào một phương thức, giá trị của biến đó sẽ được sao chép và truyền cho phương thức.

- **Ví dụ:**
    ```java
    public class PassByValueExample {
        public static void main(String[] args) {
            int number = 5;
            modifyNumber(number);
            System.out.println("Giá trị sau khi gọi method: " + number); // Kết quả vẫn là 5
        }

        public static void modifyNumber(int num) {
            num = 10; // Thay đổi giá trị của biến cục bộ (local variable)
        }
    }
    ```
  - Trong ví dụ trên, khi bạn truyền `number` vào phương thức `modifyNumber`, giá trị `5` được sao chép và truyền vào biến `num`. Khi `num` được thay đổi thành `10` bên trong `modifyNumber`, sự thay đổi này không ảnh hưởng đến biến `number` trong phương thức `main`.

**2. Truyền các đối tượng (Object References):**

Khi bạn truyền một đối tượng vào một phương thức, giá trị được sao chép là **địa chỉ tham chiếu** (reference) của đối tượng, chứ không phải bản thân đối tượng. Điều này có nghĩa là bạn có thể thay đổi các thuộc tính của đối tượng thông qua tham chiếu, nhưng không thể thay đổi tham chiếu để nó trỏ đến một đối tượng khác.

- **Ví dụ:**
    ```java
    public class PassByValueExample {
        public static void main(String[] args) {
            Person person = new Person("John");
            modifyPerson(person);
            System.out.println("Tên sau khi gọi method: " + person.getName()); // Kết quả là "Doe"
        }

        public static void modifyPerson(Person p) {
            p.setName("Doe"); // Thay đổi thuộc tính của đối tượng
        }
    }

    class Person {
        private String name;

        public Person(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
    ```
  - Trong ví dụ này, biến `person` trong `main` chứa tham chiếu đến một đối tượng `Person`. Khi truyền `person` vào `modifyPerson`, một bản sao của tham chiếu này được tạo ra, và bạn có thể thay đổi thuộc tính `name` của đối tượng thông qua bản sao của tham chiếu. Kết quả là `name` của đối tượng `person` thực sự bị thay đổi.

**3. Khác biệt giữa `pass-by-value` và `pass-by-reference`:**

- **Pass-by-value** (truyền theo giá trị): Phương thức nhận một bản sao của giá trị được truyền vào. Mọi thay đổi trên bản sao này không ảnh hưởng đến giá trị ban đầu.
- **Pass-by-reference** (truyền theo tham chiếu): Phương thức nhận một tham chiếu đến biến gốc. Mọi thay đổi thông qua tham chiếu này sẽ ảnh hưởng trực tiếp đến biến gốc.

Java **không** phải là một ngôn ngữ `pass-by-reference`, ngay cả khi nó làm việc với các đối tượng. Thay vào đó, Java truyền giá trị của tham chiếu (giá trị của địa chỉ bộ nhớ), và đó vẫn là `pass-by-value`.

#### **Tóm lại:**
- Khi truyền các biến kiểu nguyên thủy vào phương thức, giá trị của chúng được sao chép và thay đổi trong phương thức không ảnh hưởng đến biến gốc.
- Khi truyền các đối tượng, giá trị của tham chiếu (địa chỉ) được sao chép. Điều này cho phép bạn thay đổi các thuộc tính của đối tượng được tham chiếu, nhưng không thể thay đổi tham chiếu để trỏ đến đối tượng khác.