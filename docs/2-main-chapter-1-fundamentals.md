Chương 1 trong bài thi OCP Java 11 tập trung vào những kiến thức cơ bản và nâng cao về Java, bao gồm các lớp, giao diện (interfaces), và các biểu thức lambda. Dưới đây là chi tiết về các chủ đề này cùng với ví dụ minh họa:

### 1. **Java Fundamentals**

#### a. **Create and Use Final Classes**

- **Lớp final** là lớp không thể bị kế thừa. Khi bạn khai báo một lớp là `final`, bạn đảm bảo rằng không có lớp nào khác có thể mở rộng lớp đó.

**Ví dụ:**

```java
public final class ImmutableClass {
    private int value;

    public ImmutableClass(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}

// Lớp này sẽ báo lỗi khi cố gắng kế thừa ImmutableClass
// public class ExtendedClass extends ImmutableClass {}
```

#### b. **Create and Use Inner, Nested, and Anonymous Classes**

- **Inner Class**: Lớp bên trong một lớp khác. Nó có thể truy cập vào các thành viên của lớp chứa nó.

**Ví dụ:**

```java
public class OuterClass {
    private String outerField = "Outer";

    class InnerClass {
        public void display() {
            System.out.println("Accessing from InnerClass: " + outerField);
        }
    }
}
```

- **Static Nested Class**: Lớp bên trong một lớp khác mà không cần tham chiếu đến một đối tượng của lớp chứa. Không thể truy cập các thành viên không static của lớp chứa.

**Ví dụ:**

```java
public class OuterClass {
    private static String staticOuterField = "Static Outer";

    static class StaticNestedClass {
        public void display() {
            System.out.println("Accessing from StaticNestedClass: " + staticOuterField);
        }
    }
}
```

- **Anonymous Class**: Lớp không có tên, thường được sử dụng để triển khai giao diện hoặc lớp trừu tượng tại chỗ.

**Ví dụ:**

```java
Runnable runnable = new Runnable() {
    @Override
    public void run() {
        System.out.println("Anonymous class implementation of Runnable");
    }
};
```

#### c. **Create and Use Enumerations**

- **Enumeration (enum)**: Lớp đặc biệt dùng để định nghĩa một tập hợp các hằng số. Enums cung cấp một cách để nhóm các hằng số có liên quan lại với nhau.

**Ví dụ:**

```java
public enum Day {
    SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY;
}
```

### 2. **Java Interfaces**

#### a. **Create and Use Interfaces with Default Methods**

- **Default Methods**: Phương thức trong giao diện có thể có triển khai mặc định. Điều này cho phép thêm các phương thức mới vào giao diện mà không phá vỡ các lớp hiện có.

**Ví dụ:**

```java
interface MyInterface {
    default void defaultMethod() {
        System.out.println("Default method in interface");
    }
}

public class MyClass implements MyInterface {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.defaultMethod();
    }
}
```

#### b. **Create and Use Interfaces with Private Methods**

- **Private Methods**: Kể từ Java 9, giao diện có thể có các phương thức private để chia sẻ mã giữa các phương thức default hoặc static mà không bị lộ ra ngoài.

**Ví dụ:**

```java
interface MyInterface {
    private void privateMethod() {
        System.out.println("Private method");
    }

    default void defaultMethod() {
        privateMethod();
    }
}
```

### 3. **Functional Interface and Lambda Expressions**

#### a. **Define and Write Functional Interfaces**

- **Functional Interface**: Giao diện có đúng một phương thức trừu tượng (abstract method). Các functional interfaces có thể được sử dụng với các biểu thức lambda.

**Ví dụ:**

```java
@FunctionalInterface
public interface MyFunctionalInterface {
    void singleAbstractMethod();
}
```

#### b. **Create and Use Lambda Expressions**

- **Lambda Expressions**: Cung cấp một cách ngắn gọn để định nghĩa các phương thức của functional interfaces. Lambda expressions có thể bao gồm các biểu thức, statements, và các tham số lambda.

**Ví dụ:**

```java
// Functional Interface
@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

// Lambda Expression
MathOperation addition = (a, b) -> a + b;
System.out.println("Addition: " + addition.operate(5, 3));
```

- **Statement Lambdas**: Khi lambda chứa nhiều câu lệnh, cần sử dụng dấu ngoặc nhọn và từ khóa `return`.

**Ví dụ:**

```java
MathOperation subtraction = (a, b) -> {
    int result = a - b;
    return result;
};
System.out.println("Subtraction: " + subtraction.operate(5, 3));
```

- **Local Variable for Lambda Parameters**: Các biến bên ngoài (biến local) có thể được sử dụng trong lambda, nhưng chúng phải là final hoặc effectively final.

**Ví dụ:**

```java
int factor = 2;
MathOperation multiplication = (a, b) -> a * b * factor;
System.out.println("Multiplication: " + multiplication.operate(5, 3));
```

Những chủ đề này cung cấp nền tảng vững chắc để bạn hiểu cách xây dựng và sử dụng các lớp, giao diện, và biểu thức lambda trong Java.