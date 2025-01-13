### Chapter 19: I/O (Input/Output) in Java

I/O in Java deals with handling input and output data streams and files, which enables applications to perform actions outside the scope of memory, such as reading from or writing to files or interacting with the console. This chapter primarily focuses on the `java.io` and `java.nio.file` APIs.

---

### 1. **I/O Fundamentals and NIO.2**

#### **I/O Fundamentals**
Java provides two core APIs for working with I/O:
1. **`java.io`**:
    - Provides classes for stream-based I/O.
    - Works with byte streams (`InputStream`/`OutputStream`) and character streams (`Reader`/`Writer`).

2. **`java.nio` and `java.nio.file`**:
    - Introduces the New I/O (NIO) package for more flexible and scalable I/O operations.
    - Features include non-blocking I/O, file channels, and advanced file manipulation using `Path` and `Files`.

#### **Key Concepts**
- **Streams**: A continuous flow of data, either input (reading) or output (writing).
- **Buffered Streams**: Improve efficiency by reducing direct interactions with the underlying file system.
- **Path and Files API (NIO.2)**: Simplifies file operations like creating, reading, writing, and deleting files or directories.

---

### 2. **Reading and Writing Data**

#### **Read and Write Console Data**

The `Console` class allows interaction with the user via the terminal:
- **`System.out`**: Standard output stream for writing to the console.
- **`System.in`**: Standard input stream for reading from the console.

**Example: Reading user input using `Console`:**
```java
import java.io.Console;

public class ConsoleExample {
    public static void main(String[] args) {
        Console console = System.console();
        if (console == null) {
            System.out.println("No console available");
            return;
        }

        String username = console.readLine("Enter your username: ");
        char[] password = console.readPassword("Enter your password: ");

        System.out.println("Welcome, " + username + "!");
    }
}
```

---

#### **Read and Write File Data Using Streams**

1. **Byte Streams**:
    - Used for binary data, e.g., images or videos.
    - Classes: `FileInputStream`, `FileOutputStream`.

2. **Character Streams**:
    - Used for text data.
    - Classes: `FileReader`, `FileWriter`.

**Example: Writing to a file using `FileWriter`:**
```java
import java.io.FileWriter;
import java.io.IOException;

public class WriteFileExample {
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("example.txt")) {
            writer.write("Hello, world!\n");
            writer.write("This is a file-writing example.");
            System.out.println("Data written to file successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

**Example: Reading from a file using `FileReader`:**
```java
import java.io.FileReader;
import java.io.IOException;

public class ReadFileExample {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("example.txt")) {
            int character;
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

---

### 3. **Serialization and Deserialization**

Serialization is the process of converting an object into a stream of bytes so it can be stored in a file or transferred across a network. Deserialization reverses the process.

#### **Steps for Serialization**
1. Implement the `Serializable` interface in the class.
2. Use `ObjectOutputStream` to write the object to a file.
3. Use `ObjectInputStream` to read the object from the file.

**Example: Serialize and Deserialize an Object**
```java
import java.io.*;

class Person implements Serializable {
    private static final long serialVersionUID = 1L; // Recommended for Serializable classes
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

        // Serialize the object
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            Person person = new Person("John Doe", 30);
            oos.writeObject(person);
            System.out.println("Object serialized: " + person);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialize the object
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Person person = (Person) ois.readObject();
            System.out.println("Object deserialized: " + person);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
```

#### Output:
```
Object serialized: Person{name='John Doe', age=30}
Object deserialized: Person{name='John Doe', age=30}
```

---

### 4. **NIO.2 File Operations**

The `java.nio.file` package provides a modern way to work with files and directories.

#### **Important Classes**
- **`Path`**: Represents file paths.
- **`Files`**: Provides utility methods for file manipulation.

#### **Example: Creating, Writing, and Reading Files with NIO.2**
```java
import java.nio.file.*;
import java.io.IOException;

public class NIO2FileExample {
    public static void main(String[] args) {
        Path filePath = Paths.get("nio_example.txt");

        try {
            // Create a new file
            Files.write(filePath, "Hello, NIO.2!".getBytes());
            System.out.println("File created and written.");

            // Read the file
            String content = Files.readString(filePath);
            System.out.println("File content: " + content);

            // Delete the file
            Files.delete(filePath);
            System.out.println("File deleted.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

---

### Summary of Key Concepts:
1. **I/O Streams**:
    - Byte streams for binary data.
    - Character streams for text data.
2. **Serialization**:
    - Converting objects to a byte stream to persist data.
3. **NIO.2**:
    - A modern API for file operations using `Path` and `Files`.

These concepts allow Java applications to efficiently read/write data and persist objects across program executions.