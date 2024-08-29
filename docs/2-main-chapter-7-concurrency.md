### Chapter 7: Concurrency

#### 1. **Concurrency**

##### a. **Create Worker Threads Using `Runnable`, `Callable`, and Use an `ExecutorService` to Concurrently Execute Tasks**

- **Runnable**: Là một interface đơn giản đại diện cho một task có thể chạy trong một thread nhưng không trả về giá trị. Bạn chỉ cần implement phương thức `run()` của `Runnable` và khởi tạo một `Thread` để chạy nó.

**Ví dụ**:

```java
public class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Task is running in: " + Thread.currentThread().getName());
    }
}

public class Main {
    public static void main(String[] args) {
        Thread thread = new Thread(new MyRunnable());
        thread.start(); // Bắt đầu chạy thread
    }
}
```

- **Callable**: Khác với `Runnable`, `Callable` có thể trả về một giá trị và có thể ném ngoại lệ. `Callable` có phương thức `call()` thay vì `run()`.

**Ví dụ**:

```java
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class MyCallable implements Callable<Integer> {
    @Override
    public Integer call() {
        return 123;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Callable<Integer> callable = new MyCallable();
        FutureTask<Integer> futureTask = new FutureTask<>(callable);
        Thread thread = new Thread(futureTask);
        thread.start();
        System.out.println("Result from callable: " + futureTask.get());
    }
}
```

- **ExecutorService**: Là một framework để quản lý các thread trong ứng dụng một cách hiệu quả. Bạn có thể sử dụng `ExecutorService` để quản lý các thread, pool thread, và chạy các task đồng thời.

**Ví dụ**:

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.execute(new MyRunnable());
        executorService.submit(new MyCallable());
        executorService.shutdown(); // Kết thúc ExecutorService
    }
}
```

##### b. **Use `java.util.concurrent` Collections and Classes Including `CyclicBarrier` and `CopyOnWriteArrayList`**

- **CyclicBarrier**: Là một đồng hồ đếm ngược cho phép một nhóm các thread chờ nhau tại một điểm chung (barrier) cho đến khi tất cả các thread đã đến barrier, sau đó tất cả các thread sẽ tiếp tục chạy.

**Ví dụ**:

```java
import java.util.concurrent.CyclicBarrier;

public class Main {
    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(3, () -> System.out.println("All threads have reached the barrier."));

        Runnable task = () -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is waiting at the barrier.");
                barrier.await();
                System.out.println(Thread.currentThread().getName() + " is released.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        new Thread(task).start();
        new Thread(task).start();
        new Thread(task).start();
    }
}
```

- **CopyOnWriteArrayList**: Là một phiên bản thread-safe của `ArrayList`, nơi mà tất cả các thao tác thay đổi cấu trúc như thêm, xóa sẽ tạo ra một bản sao mới của mảng bên dưới. Điều này làm cho `CopyOnWriteArrayList` đặc biệt hữu ích khi danh sách được đọc thường xuyên nhưng thay đổi ít.

**Ví dụ**:

```java
import java.util.concurrent.CopyOnWriteArrayList;

public class Main {
    public static void main(String[] args) {
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("A");
        list.add("B");

        for (String item : list) {
            System.out.println(item);
            list.add("C"); // Thêm một phần tử trong khi đang duyệt
        }

        System.out.println("Final list: " + list);
    }
}
```

##### c. **Write Thread-Safe Code**

- **Thread-safety**: Đảm bảo rằng một phần code có thể được thực thi an toàn bởi nhiều thread cùng lúc mà không gây ra các vấn đề như xung đột dữ liệu. Có thể sử dụng các cơ chế đồng bộ hóa như từ khóa `synchronized`, các cấu trúc dữ liệu thread-safe, hoặc các atomic class trong `java.util.concurrent.atomic`.

**Ví dụ về `synchronized`**:

```java
public class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}
```

##### d. **Identify Threading Problems Such as Deadlocks and Livelocks**

- **Deadlock**: Xảy ra khi hai hoặc nhiều thread bị khóa lẫn nhau, mỗi thread chờ đợi một tài nguyên mà thread khác đang giữ, dẫn đến tình trạng không thread nào có thể tiếp tục.

**Ví dụ**:

```java
public class Deadlock {
    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void method1() {
        synchronized (lock1) {
            synchronized (lock2) {
                System.out.println("method1");
            }
        }
    }

    public void method2() {
        synchronized (lock2) {
            synchronized (lock1) {
                System.out.println("method2");
            }
        }
    }

    public static void main(String[] args) {
        Deadlock deadlock = new Deadlock();
        new Thread(deadlock::method1).start();
        new Thread(deadlock::method2).start();
    }
}
```

- **Livelock**: Xảy ra khi hai hoặc nhiều thread đang phản ứng với nhau theo cách khiến công việc không thể tiến triển. Thay vì khóa lẫn nhau, các thread liên tục thay đổi trạng thái để cố gắng tránh xung đột nhưng không thành công.

#### 2. **Parallel Streams**

##### a. **Develop Code That Uses Parallel Streams**

- **Parallel Stream**: Cho phép xử lý các phần tử của một stream đồng thời bằng cách chia stream thành nhiều sub-stream và xử lý chúng song song. Sử dụng phương thức `parallelStream()` để tạo một parallel stream.

**Ví dụ**:

```java
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Java", "Parallel", "Stream", "Example");
        words.parallelStream().forEach(System.out::println);
    }
}
```

##### b. **Implement Decomposition and Reduction with Streams**

- **Decomposition**: Parallel streams chia nhỏ dữ liệu để xử lý song song. Quá trình này tự động được quản lý bởi framework stream.

- **Reduction**: Là quá trình gộp các kết quả từ các sub-stream lại với nhau để cho ra kết quả cuối cùng. `reduce()` là một phương thức phổ biến dùng cho việc này.

**Ví dụ**:

```java
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = numbers.parallelStream().reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);
    }
}
```

**Tóm tắt**: Chương này tập trung vào cách quản lý các thread và xử lý dữ liệu song song trong Java. Bằng cách hiểu các khái niệm và ví dụ về `Runnable`, `Callable`, `ExecutorService`, và các cấu trúc dữ liệu thread-safe, bạn có thể viết code hiệu quả và thread-safe. Đồng thời, việc sử dụng parallel streams cho phép xử lý dữ liệu nhanh chóng, đặc biệt là khi làm việc với các tập dữ liệu lớn.