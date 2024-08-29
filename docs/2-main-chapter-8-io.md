### Chapter 8: I/O (Input/Output)

#### 1. **I/O Fundamentals and NIO2**

##### a. **Read Data from and Write Console and File Data Using I/O Streams**

**I/O Streams** là một khái niệm trong Java dùng để đọc và ghi dữ liệu từ các nguồn khác nhau như file, console, hoặc network. Các stream trong Java có thể được phân loại thành hai loại chính:
- **Byte Streams**: Đọc và ghi dữ liệu dưới dạng byte (`InputStream` và `OutputStream`).
- **Character Streams**: Đọc và ghi dữ liệu dưới dạng ký tự (`Reader` và `Writer`).

**Ví dụ về việc đọc và ghi dữ liệu từ console**:

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class ConsoleIOExample {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter writer = new PrintWriter(System.out, true);

        writer.println("Enter your name:");
        String name = reader.readLine();
        writer.println("Hello, " + name);
    }
}
```

**Giải thích**:
- `BufferedReader` và `InputStreamReader` được dùng để đọc dòng văn bản từ console.
- `PrintWriter` giúp ghi dữ liệu ra console.

**Ví dụ về việc đọc và ghi dữ liệu từ file**:

```java
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileIOExample {
    public static void main(String[] args) {
        String inputFilePath = "input.txt";
        String outputFilePath = "output.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFilePath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

**Giải thích**:
- `FileReader` và `FileWriter` được dùng để đọc và ghi file.
- `BufferedReader` và `BufferedWriter` giúp cải thiện hiệu suất bằng cách cung cấp một bộ đệm.

##### b. **Use I/O Streams to Read and Write Files**

**I/O Streams** được sử dụng để đọc và ghi dữ liệu từ file một cách chi tiết hơn. Dưới đây là các ví dụ về việc sử dụng `FileInputStream` và `FileOutputStream` để làm việc với dữ liệu nhị phân (binary data).

**Ví dụ về việc đọc và ghi dữ liệu nhị phân**:

```java
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BinaryFileIOExample {
    public static void main(String[] args) {
        String inputFilePath = "input.bin";
        String outputFilePath = "output.bin";

        try (FileInputStream fis = new FileInputStream(inputFilePath);
             FileOutputStream fos = new FileOutputStream(outputFilePath)) {

            int byteData;
            while ((byteData = fis.read()) != -1) {
                fos.write(byteData);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

**Giải thích**:
- `FileInputStream` và `FileOutputStream` được dùng để đọc và ghi dữ liệu nhị phân từ và tới file.

##### c. **Read and Write Objects by Using Serialization**

**Serialization** là quá trình chuyển đổi một đối tượng Java thành một chuỗi byte để có thể lưu trữ đối tượng đó vào file hoặc truyền qua network. Ngược lại, **deserialization** là quá trình chuyển đổi chuỗi byte đó trở lại thành đối tượng.

Để một đối tượng có thể được serialize, lớp của nó phải implement interface `Serializable`.

**Ví dụ về việc serialization và deserialization**:

```java
import java.io.*;

class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class SerializationExample {
    public static void main(String[] args) {
        String filePath = "person.ser";

        // Serialize object to file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            Person person = new Person("John Doe", 30);
            oos.writeObject(person);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize object from file
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Person person = (Person) ois.readObject();
            System.out.println("Deserialized Person: " + person);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
```

**Giải thích**:
- `ObjectOutputStream` và `ObjectInputStream` được sử dụng để ghi và đọc đối tượng từ file.
- Lớp `Person` phải implement `Serializable` để đối tượng của nó có thể được serialize.

**Tóm tắt**: Chương này tập trung vào các kỹ thuật cơ bản và nâng cao liên quan đến việc xử lý I/O trong Java, bao gồm việc đọc và ghi dữ liệu từ console và file bằng cách sử dụng I/O Streams, và serialization để lưu trữ và khôi phục các đối tượng Java. Các ví dụ trên giúp làm rõ cách sử dụng các API này một cách hiệu quả.