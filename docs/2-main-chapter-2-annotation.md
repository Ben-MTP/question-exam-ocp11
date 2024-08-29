### Chapter 2: Annotations

Annotations trong Java là một cơ chế mạnh mẽ cho phép bạn thêm metadata vào mã nguồn của bạn. Metadata này không ảnh hưởng trực tiếp đến logic của chương trình nhưng có thể được sử dụng bởi các công cụ và framework để thực hiện các chức năng khác nhau như kiểm tra lỗi, tạo mã tự động, cấu hình, v.v.

Dưới đây là giải thích chi tiết về các vấn đề liên quan đến annotations cùng với ví dụ minh họa:

### 1. **Describe the Purpose of Annotations and Typical Usage Patterns**

**Mục đích của Annotations:**
Annotations cung cấp thông tin bổ sung cho các phần tử của mã nguồn như lớp, phương thức, hoặc biến. Chúng có thể được sử dụng để:

- **Cung cấp metadata**: Thông tin về cách các phần tử nên được xử lý hoặc kiểm tra.
- **Tạo mã tự động**: Dùng với các công cụ tạo mã tự động.
- **Thực thi logic bổ sung**: Ví dụ, tự động thực hiện các kiểm tra hoặc cấu hình trong các framework.

**Mẫu sử dụng điển hình:**

- **Java Frameworks**: Các framework như Spring hoặc Hibernate sử dụng annotations để cấu hình các đối tượng và hành vi.
- **Kiểm tra**: Các công cụ kiểm tra như JUnit sử dụng annotations để chỉ định các phương thức kiểm tra.

### 2. **Apply Annotations to Classes and Methods**

Bạn có thể áp dụng annotations cho các lớp, phương thức, biến, hoặc tham số. Ví dụ:

**Lớp với Annotation:**

```java
@Deprecated
public class OldClass {
    // Lớp này được đánh dấu là deprecated, tức là không nên sử dụng
}
```

**Phương thức với Annotation:**

```java
public class Example {
    @Override
    public String toString() {
        return "Override Example";
    }
}
```

- **@Override**: Đánh dấu rằng phương thức này đang ghi đè một phương thức từ lớp cha.
- **@Deprecated**: Đánh dấu rằng lớp hoặc phương thức đã lỗi thời và không nên được sử dụng nữa.

**Annotation cho phương thức:**

```java
public class MyService {
    @PostConstruct
    public void initialize() {
        // Phương thức này sẽ được gọi sau khi bean được khởi tạo
    }
}
```

- **@PostConstruct**: Trong Spring, annotation này đánh dấu phương thức mà bạn muốn được gọi sau khi đối tượng đã được khởi tạo.

### 3. **Describe Commonly Used Annotations in the JDK**

Một số annotations phổ biến trong JDK bao gồm:

- **@Override**: Đánh dấu rằng phương thức này ghi đè một phương thức của lớp cha.
- **@Deprecated**: Đánh dấu rằng lớp, phương thức, hoặc trường đã lỗi thời và không nên được sử dụng.
- **@SuppressWarnings**: Chỉ định rằng các cảnh báo nhất định nên bị bỏ qua. Ví dụ:

    ```java
    @SuppressWarnings("unchecked")
    public void myMethod() {
        // Cảnh báo về unchecked cast sẽ bị bỏ qua
    }
    ```

- **@FunctionalInterface**: Đánh dấu rằng một giao diện là functional interface, có đúng một phương thức trừu tượng. 

    ```java
    @FunctionalInterface
    public interface MyFunctionalInterface {
        void singleAbstractMethod();
    }
    ```

### 4. **Declare Custom Annotations**

Bạn có thể tạo các annotations tùy chỉnh của riêng bạn. Để tạo một annotation tùy chỉnh, bạn cần định nghĩa annotation và chỉ định nơi mà nó có thể được áp dụng (class, method, field, v.v.).

**Ví dụ:**

```java
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MyCustomAnnotation {
    String description() default "No description";
}
```

- **@Retention(RetentionPolicy.RUNTIME)**: Chỉ định rằng annotation sẽ được giữ lại trong runtime, có thể được truy cập qua reflection.
- **@Target(ElementType.METHOD)**: Chỉ định rằng annotation chỉ có thể được áp dụng cho các phương thức.

**Sử dụng Annotation Tùy Chỉnh:**

```java
public class MyClass {
    @MyCustomAnnotation(description = "This is a custom annotation")
    public void myMethod() {
        // Method implementation
    }
}
```

**Lấy thông tin từ Annotation qua Reflection:**

```java
import java.lang.reflect.Method;

public class AnnotationExample {
    public static void main(String[] args) throws Exception {
        Method method = MyClass.class.getMethod("myMethod");
        if (method.isAnnotationPresent(MyCustomAnnotation.class)) {
            MyCustomAnnotation annotation = method.getAnnotation(MyCustomAnnotation.class);
            System.out.println("Annotation description: " + annotation.description());
        }
    }
}
```

Trên đây là chi tiết về annotations trong Java, cách áp dụng, các annotation phổ biến và cách tạo annotation tùy chỉnh. Hy vọng nó sẽ giúp bạn hiểu rõ hơn về cách sử dụng annotations trong Java.