### Chapter 3: Generics and Collections

#### 1. **Generics and Collections**

##### a. **Use Wrapper Classes, Autoboxing, and Autounboxing**

- **Wrapper Classes**: Java cung cấp các lớp bao bọc (wrapper classes) cho các kiểu dữ liệu cơ bản, ví dụ: `Integer`, `Double`, `Character`, v.v. Những lớp này cung cấp một cách để xử lý các kiểu dữ liệu cơ bản như các đối tượng.

**Ví dụ:**

```java
int primitiveInt = 10;
Integer wrapperInt = Integer.valueOf(primitiveInt); // Boxing
```

- **Autoboxing**: Tự động chuyển đổi từ kiểu dữ liệu cơ bản sang lớp bao bọc khi cần.

**Ví dụ:**

```java
List<Integer> list = new ArrayList<>();
list.add(10); // Autoboxing: int 10 được tự động chuyển thành Integer
```

- **Autounboxing**: Tự động chuyển đổi từ lớp bao bọc trở lại kiểu dữ liệu cơ bản khi cần.

**Ví dụ:**

```java
int number = list.get(0); // Autounboxing: Integer được tự động chuyển thành int
```

##### b. **Create and Use Generic Classes, Methods with Diamond Notation and Wildcards**

- **Generic Classes**: Cho phép bạn định nghĩa lớp mà có thể làm việc với nhiều kiểu dữ liệu khác nhau mà không cần tạo nhiều lớp khác nhau.

**Ví dụ:**

```java
public class Box<T> {
    private T content;

    public void setContent(T content) {
        this.content = content;
    }

    public T getContent() {
        return content;
    }
}

// Sử dụng lớp generic
Box<String> stringBox = new Box<>();
stringBox.setContent("Hello");
String content = stringBox.getContent();
```

- **Generic Methods**: Các phương thức có thể được định nghĩa với các tham số kiểu dữ liệu generic.

**Ví dụ:**

```java
public <T> void printArray(T[] array) {
    for (T element : array) {
        System.out.println(element);
    }
}
```

- **Diamond Notation**: Được sử dụng để rút ngắn cú pháp khi khai báo các đối tượng generic, bằng cách để compiler suy đoán kiểu dữ liệu.

**Ví dụ:**

```java
Map<String, List<Integer>> map = new HashMap<>();
```

- **Wildcards**: Cho phép bạn làm việc với các kiểu dữ liệu không xác định. 

**Ví dụ:**

    - **`? extends T`**: Đại diện cho các kiểu dữ liệu là `T` hoặc các kiểu con của `T`.

    ```java
    public void processElements(List<? extends Number> list) {
        for (Number number : list) {
            System.out.println(number);
        }
    }
    ```

    - **`? super T`**: Đại diện cho các kiểu dữ liệu là `T` hoặc các kiểu cha của `T`.

    ```java
    public void addNumbers(List<? super Integer> list) {
        list.add(10); // Integer là kiểu con của Number
    }
    ```

##### c. **Describe the Collections Framework and Use Key Collection Interfaces**

- **Collections Framework**: Cung cấp một tập hợp các lớp và giao diện để làm việc với các cấu trúc dữ liệu như danh sách, tập hợp và bản đồ.

- **Key Collection Interfaces:**

    - **List**: Một danh sách có thể chứa các phần tử trùng lặp và cho phép truy cập theo chỉ số.

    **Ví dụ:**

    ```java
    List<String> list = new ArrayList<>();
    list.add("A");
    list.add("B");
    String firstElement = list.get(0);
    ```

    - **Set**: Một tập hợp không cho phép các phần tử trùng lặp.

    **Ví dụ:**

    ```java
    Set<String> set = new HashSet<>();
    set.add("A");
    set.add("B");
    set.add("A"); // "A" sẽ không được thêm lần nữa
    ```

    - **Map**: Một cấu trúc dữ liệu lưu trữ các cặp khóa-giá trị.

    **Ví dụ:**

    ```java
    Map<String, Integer> map = new HashMap<>();
    map.put("A", 1);
    map.put("B", 2);
    int value = map.get("A");
    ```

##### d. **Use Comparator and Comparable Interfaces**

- **Comparable**: Giao diện này cho phép so sánh đối tượng của lớp với các đối tượng khác cùng loại để xác định thứ tự của chúng.

**Ví dụ:**

```java
public class Person implements Comparable<Person> {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Person other) {
        return this.name.compareTo(other.name);
    }
}
```

- **Comparator**: Giao diện này cho phép bạn định nghĩa cách so sánh hai đối tượng của lớp bất kỳ để sắp xếp.

**Ví dụ:**

```java
import java.util.*;

public class PersonComparator implements Comparator<Person> {
    @Override
    public int compare(Person p1, Person p2) {
        return p1.getName().compareTo(p2.getName());
    }
}

// Sử dụng Comparator để sắp xếp danh sách
List<Person> people = Arrays.asList(new Person("John"), new Person("Alice"));
people.sort(new PersonComparator());
```

##### e. **Create and Use Convenience Methods for Collections**

- **Convenience Methods**: Các phương thức tiện ích giúp thực hiện các thao tác phổ biến trên collections một cách dễ dàng hơn.

**Ví dụ:**

- **`Collections.sort`**: Sắp xếp một danh sách.

```java
List<String> list = Arrays.asList("B", "A", "C");
Collections.sort(list);
```

- **`Collections.shuffle`**: Trộn ngẫu nhiên các phần tử trong một danh sách.

```java
List<String> list = Arrays.asList("A", "B", "C");
Collections.shuffle(list);
```

- **`Collections.max`** và **`Collections.min`**: Tìm giá trị lớn nhất và nhỏ nhất trong một danh sách.

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
int max = Collections.max(numbers);
int min = Collections.min(numbers);
```

### 2. **Java Stream API**

##### a. **Use Lambda Expressions and Method References**

- **Lambda Expressions**: Cung cấp một cách ngắn gọn để viết các biểu thức của các phương thức của functional interfaces.

**Ví dụ:**

```java
List<String> names = Arrays.asList("John", "Jane", "Jack");
names.forEach(name -> System.out.println(name));
```

- **Method References**: Cung cấp một cách ngắn gọn hơn để truyền một phương thức làm đối số cho các phương thức của functional interfaces.

**Ví dụ:**

```java
List<String> names = Arrays.asList("John", "Jane", "Jack");
names.forEach(System.out::println); // Sử dụng method reference thay vì lambda
```

**Các thao tác phổ biến với Stream API:**

- **Filter**: Lọc các phần tử trong stream.

```java
List<String> names = Arrays.asList("John", "Jane", "Jack");
List<String> filteredNames = names.stream()
                                   .filter(name -> name.startsWith("J"))
                                   .collect(Collectors.toList());
```

- **Map**: Áp dụng một hàm cho mỗi phần tử trong stream và trả về một stream mới.

```java
List<String> names = Arrays.asList("John", "Jane", "Jack");
List<String> upperCaseNames = names.stream()
                                   .map(String::toUpperCase)
                                   .collect(Collectors.toList());
```

- **Reduce**: Thực hiện một phép toán giảm thiểu trên các phần tử của stream.

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
int sum = numbers.stream()
                  .reduce(0, (a, b) -> a + b);
```

Những kiến thức trên cung cấp cái nhìn tổng quan về Generics, Collections và Stream API trong Java. Chúng giúp bạn làm việc hiệu quả hơn với các cấu trúc dữ liệu và xử lý tập hợp dữ liệu một cách linh hoạt và mạnh mẽ.