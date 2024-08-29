### Chapter 4: Functional Programming

#### 1. **Java Stream API**

##### a. **Describe the Stream Interface and Pipelines**

- **Stream Interface**: `Stream` trong Java là một abstraction giúp bạn xử lý các chuỗi dữ liệu một cách mạch lạc, tuần tự và dễ hiểu. `Stream` không lưu trữ dữ liệu mà thay vào đó hoạt động trên dữ liệu từ các nguồn như collections, arrays, hoặc I/O channels. Các thao tác trên `Stream` có thể là các thao tác intermediate (như `filter`, `map`) hoặc terminal (như `forEach`, `collect`).

**Ví dụ:**

```java
List<String> names = Arrays.asList("John", "Jane", "Jack", "Doe");
Stream<String> nameStream = names.stream();
```

- **Pipelines**: Một pipeline trong `Stream` là chuỗi các thao tác xử lý dữ liệu liên tiếp, bắt đầu từ một nguồn dữ liệu, qua các bước xử lý trung gian, và kết thúc bằng một thao tác cuối cùng (terminal operation).

**Ví dụ:**

```java
List<String> names = Arrays.asList("John", "Jane", "Jack", "Doe");
names.stream()
     .filter(name -> name.startsWith("J"))
     .map(String::toUpperCase)
     .forEach(System.out::println);
```

Trong ví dụ trên:
- `stream()` tạo ra một `Stream`.
- `filter(name -> name.startsWith("J"))` là một thao tác intermediate lọc các tên bắt đầu bằng "J".
- `map(String::toUpperCase)` là một thao tác intermediate khác, chuyển đổi các tên thành chữ hoa.
- `forEach(System.out::println)` là thao tác terminal, in ra kết quả.

##### b. **Use Lambda Expressions and Method References**

- **Lambda Expressions**: Đây là một cách ngắn gọn để biểu diễn một phương thức dưới dạng hàm ẩn danh.

**Ví dụ:**

```java
List<String> names = Arrays.asList("John", "Jane", "Jack");
names.forEach(name -> System.out.println(name)); // Lambda expression
```

- **Method References**: Method references là một cách khác của lambda expression, giúp code ngắn gọn hơn khi bạn chỉ cần tham chiếu đến một phương thức đã tồn tại.

**Ví dụ:**

```java
names.forEach(System.out::println); // Method reference
```

#### 2. **Built-in Functional Interfaces**

##### a. **Use Interfaces from the java.util.function Package**

Java cung cấp một số giao diện hàm (functional interfaces) tiêu chuẩn trong gói `java.util.function` để hỗ trợ lập trình hàm.

##### b. **Use Core Functional Interfaces**

- **Predicate**: Đại diện cho một hàm nhận một tham số và trả về một giá trị boolean.

**Ví dụ:**

```java
Predicate<String> isLongerThan5 = s -> s.length() > 5;
System.out.println(isLongerThan5.test("Hello")); // false
```

- **Consumer**: Đại diện cho một hàm nhận một tham số và không trả về giá trị nào (void).

**Ví dụ:**

```java
Consumer<String> print = s -> System.out.println(s);
print.accept("Hello"); // In ra "Hello"
```

- **Function**: Đại diện cho một hàm nhận một tham số và trả về một giá trị.

**Ví dụ:**

```java
Function<String, Integer> length = s -> s.length();
System.out.println(length.apply("Hello")); // 5
```

- **Supplier**: Đại diện cho một hàm không nhận tham số nào nhưng trả về một giá trị.

**Ví dụ:**

```java
Supplier<Double> randomValue = () -> Math.random();
System.out.println(randomValue.get());
```

##### c. **Use Primitive and Binary Variations of Base Interfaces**

- **Primitive Variations**: Ví dụ như `IntPredicate`, `DoubleConsumer`, `IntSupplier`, giúp tránh boxing/unboxing.

**Ví dụ:**

```java
IntPredicate isEven = n -> n % 2 == 0;
System.out.println(isEven.test(4)); // true
```

- **Binary Variations**: Ví dụ như `BiPredicate`, `BiConsumer`, `BiFunction`, nhận hai tham số.

**Ví dụ:**

```java
BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;
System.out.println(sum.apply(3, 5)); // 8
```

#### 3. **Lambda Operations on Streams**

##### a. **Extract Stream Data Using map, peek, and flatMap Methods**

- **map**: Chuyển đổi các phần tử trong stream.

**Ví dụ:**

```java
List<String> names = Arrays.asList("John", "Jane", "Jack");
List<Integer> lengths = names.stream()
                             .map(String::length)
                             .collect(Collectors.toList());
```

- **peek**: Cho phép xem hoặc làm gì đó với mỗi phần tử mà không thay đổi chúng.

**Ví dụ:**

```java
names.stream()
     .peek(System.out::println)
     .collect(Collectors.toList());
```

- **flatMap**: Chuyển đổi mỗi phần tử thành một `Stream` và sau đó “dẹt” các `Stream` đó thành một `Stream` duy nhất.

**Ví dụ:**

```java
List<List<String>> listOfLists = Arrays.asList(
    Arrays.asList("a", "b"), Arrays.asList("c", "d"));
List<String> flattenedList = listOfLists.stream()
                                        .flatMap(List::stream)
                                        .collect(Collectors.toList());
```

##### b. **Search Stream Data Using findFirst, findAny, anyMatch, allMatch, and noneMatch Methods**

- **findFirst**: Tìm phần tử đầu tiên trong `Stream`.

**Ví dụ:**

```java
Optional<String> first = names.stream().findFirst();
```

- **findAny**: Tìm bất kỳ phần tử nào trong `Stream` (có thể hữu ích trong môi trường song song).

**Ví dụ:**

```java
Optional<String> any = names.stream().findAny();
```

- **anyMatch**: Kiểm tra xem có bất kỳ phần tử nào trong `Stream` thỏa mãn điều kiện không.

**Ví dụ:**

```java
boolean hasNameStartingWithJ = names.stream().anyMatch(name -> name.startsWith("J"));
```

- **allMatch**: Kiểm tra xem tất cả các phần tử trong `Stream` có thỏa mãn điều kiện không.

**Ví dụ:**

```java
boolean allStartWithJ = names.stream().allMatch(name -> name.startsWith("J"));
```

- **noneMatch**: Kiểm tra xem không có phần tử nào trong `Stream` thỏa mãn điều kiện.

**Ví dụ:**

```java
boolean noneStartWithZ = names.stream().noneMatch(name -> name.startsWith("Z"));
```

##### c. **Use the Optional Class**

`Optional` là một container object có thể chứa giá trị hoặc không có giá trị (null). Nó giúp tránh lỗi `NullPointerException`.

**Ví dụ:**

```java
Optional<String> optionalName = names.stream().findFirst();
optionalName.ifPresent(System.out::println);
```

##### d. **Perform Calculations Using count, max, min, average, and sum Stream Operations**

- **count**: Đếm số phần tử trong `Stream`.

**Ví dụ:**

```java
long count = names.stream().count();
```

- **max** và **min**: Tìm phần tử lớn nhất hoặc nhỏ nhất trong `Stream`.

**Ví dụ:**

```java
Optional<String> maxName = names.stream().max(Comparator.comparing(String::length));
```

- **sum** và **average**: Tính tổng và trung bình các giá trị trong `Stream`.

**Ví dụ:**

```java
IntStream intStream = IntStream.of(1, 2, 3, 4, 5);
int sum = intStream.sum();
double average = intStream.average().orElse(0);
```

##### e. **Sort a Collection Using Lambda Expressions**

Bạn có thể sắp xếp một collection bằng cách sử dụng lambda expressions để chỉ định quy tắc sắp xếp.

**Ví dụ:**

```java
List<String> names = Arrays.asList("John", "Jane", "Jack");
names.sort((s1, s2) -> s1.compareTo(s2));
```

##### f. **Use Collectors with Streams, Including the groupingBy and partitioningBy Operations**

- **Collectors.groupingBy**: Nhóm các phần tử trong `Stream` dựa trên một tiêu chí nhất định.

**Ví dụ:**

```java
Map<Character, List<String>> groupedByFirstLetter = names.stream()
    .collect(Collectors.groupingBy(name -> name.charAt(0)));
```

- **Collectors.partitioningBy**: Phân chia các phần tử trong `Stream` thành hai nhóm dựa trên một điều kiện boolean.

**Ví dụ:**

```java
Map<Boolean, List<String>> partitionedByLength = names.stream()
    .collect(Collectors.partitioningBy(name -> name.length() > 3));
```

### Tóm tắt
Các khái niệm trong Functional Programming bao gồm việc sử dụng `Stream API` để thao tác dữ liệu một cách hiệu quả và mạnh mẽ, đồng thời áp dụng các functional interfaces để viết code ngắn gọn và dễ hiểu. Việc hiểu rõ các phương thức trên giúp bạn khai thác tối đa tiềm năng của lập trình hàm trong Java

.