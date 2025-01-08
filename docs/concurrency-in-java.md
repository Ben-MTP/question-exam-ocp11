## Chapter 18: Concurrency
Concurrency
Create worker threads using Runnable, Callable and use an ExecutorService to concurrently execute tasks
Use java.util.concurrent collections and classes including CyclicBarrier and CopyOnWriteArrayList
Write thread‐safe code
Identify threading problems such as deadlocks and livelocks
Parallel Streams
Develop code that uses parallel streams
Implement decomposition and reduction with streams
As you will learn in Chapter 19, “I/O,” Chapter 20 “NIO.2,” and Chapter 21, “JDBC,” computers are capable of reading and writing data to external resources. Unfortunately, as compared to CPU operations, these disk/network operations tend to be extremely slow—so slow, in fact, that if your computer's operating system were to stop and wait for every disk or network operation to finish, your computer would appear to freeze or lock up constantly.
Luckily, all modern operating systems support what is known as multithreaded processing. The idea behind multithreaded processing is to allow an application or group of applications to execute multiple tasks at he same time. This allows tasks waiting for other resources to give way to other processing requests.
Since its early days, Java has supported multithreaded programming using the Thread class. More recently, the Concurrency API was introduced. It included numerous classes for performing complex thread‐based tasks.The idea was simple: managing complex thread interactions is quite difficult for even the most skilled developers; therefore, a set of reusable features was created. The Concurrency API has grown over the years to include numerous classes and frameworks to assist you in developing complex, multithreaded applications. In this chapter, we will introduce you to the concept of threads and provide numerous ways to manage threads using the Concurrency API.
Threads and concurrency tend to be one of the more challenging topics for many programmers to grasp, as problems with threads can be frustrating even for veteran developers to understand. In practice, concurrency issues are among the most difficult problems to diagnose and resolve.


**Trong bài toán Concurrency, các vấn đề phổ biến như Deadlocks, Livelocks, và Race Conditions thường xảy ra do sự tương tác không đúng giữa các luồng (threads). Dưới đây là giải thích chi tiết từng trường hợp, ví dụ minh họa, và cách giải quyết chúng.**

---

## **1. Deadlocks**

### **Định nghĩa:**
Deadlocks xảy ra khi hai hoặc nhiều luồng chờ đợi tài nguyên mà luồng khác đang nắm giữ, dẫn đến việc tất cả các luồng bị treo vĩnh viễn.

### **Ví dụ:**
Hai threads `Thread1` và `Thread2` cố gắng khóa hai tài nguyên `Resource1` và `Resource2` theo thứ tự ngược nhau.

```java
class Resource {}

public class DeadlockExample {
    public static void main(String[] args) {
        Resource resource1 = new Resource();
        Resource resource2 = new Resource();

        Thread thread1 = new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Thread1 locked Resource1");
                try {
                    Thread.sleep(100); // Giả lập thời gian xử lý
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (resource2) {
                    System.out.println("Thread1 locked Resource2");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Thread2 locked Resource2");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (resource1) {
                    System.out.println("Thread2 locked Resource1");
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
```

### **Cách giải quyết:**
1. **Thứ tự cố định khi khóa tài nguyên:**
   - Luôn khóa các tài nguyên theo thứ tự cố định để tránh vòng lặp chờ.
   - Ví dụ: Luôn khóa `Resource1` trước rồi đến `Resource2`.

2. **Timeout:**
   - Sử dụng cơ chế timeout để dừng luồng nếu không thể lấy được khóa sau một thời gian cố định.

3. **Sử dụng các công cụ như `ReentrantLock`:**
   - Lớp `ReentrantLock` cung cấp phương thức `tryLock()` với timeout.
   ```java
   ReentrantLock lock1 = new ReentrantLock();
   ReentrantLock lock2 = new ReentrantLock();
   ```

---

## **2. Livelocks**

### **Định nghĩa:**
Livelocks xảy ra khi các luồng liên tục thay đổi trạng thái hoặc nhượng quyền kiểm soát cho nhau nhưng không tiến được tới đích, dẫn đến việc vòng lặp vô tận.

### **Ví dụ:**
Hai threads cố gắng giải quyết xung đột bằng cách nhượng quyền cho nhau, nhưng cả hai không bao giờ đạt được mục tiêu.

```java
public class LivelockExample {
    static class Worker {
        private boolean active;

        public Worker(boolean active) {
            this.active = active;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }
    }

    public static void main(String[] args) {
        Worker worker1 = new Worker(true);
        Worker worker2 = new Worker(true);

        new Thread(() -> {
            while (worker1.isActive()) {
                System.out.println("Worker1: Waiting for Worker2 to finish...");
                if (!worker2.isActive()) {
                    System.out.println("Worker1: Done!");
                    break;
                }
            }
        }).start();

        new Thread(() -> {
            while (worker2.isActive()) {
                System.out.println("Worker2: Waiting for Worker1 to finish...");
                if (!worker1.isActive()) {
                    System.out.println("Worker2: Done!");
                    break;
                }
            }
        }).start();
    }
}
```

### **Cách giải quyết:**
1. **Giới hạn số lần nhượng quyền:**
   - Áp dụng giới hạn số lần lặp để thoát khỏi vòng lặp.
2. **Cung cấp ưu tiên cố định:**
   - Gán mức độ ưu tiên cho các luồng để không có luồng nào mãi mãi nhường quyền.
3. **Sử dụng giao thức phân xử (arbitration protocol):**
   - Sử dụng một bên thứ ba (ví dụ: một semaphore hoặc một lock manager) để kiểm soát truy cập.

---

## **3. Race Conditions**

### **Định nghĩa:**
Race conditions xảy ra khi kết quả của chương trình phụ thuộc vào thứ tự thực thi của các luồng. Điều này thường xảy ra khi nhiều luồng cùng truy cập và sửa đổi tài nguyên dùng chung mà không có đồng bộ hóa.

### **Ví dụ:**
Một ví dụ đơn giản là tăng giá trị của một biến chia sẻ mà không sử dụng đồng bộ hóa.

```java
public class RaceConditionExample {
    private static int counter = 0;

    public static void main(String[] args) throws InterruptedException {
        Runnable incrementTask = () -> {
            for (int i = 0; i < 1000; i++) {
                counter++;
            }
        };

        Thread thread1 = new Thread(incrementTask);
        Thread thread2 = new Thread(incrementTask);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Counter: " + counter); // Kết quả không xác định
    }
}
```

### **Cách giải quyết:**
1. **Sử dụng từ khóa `synchronized`:**
   - Đảm bảo rằng chỉ một luồng có thể truy cập phương thức hoặc khối mã tại một thời điểm.
   ```java
   synchronized (this) {
       counter++;
   }
   ```

2. **Sử dụng các lớp trong `java.util.concurrent.atomic`:**
   - Sử dụng `AtomicInteger` hoặc các lớp tương tự để thực hiện các thao tác nguyên tử (atomic).
   ```java
   private static AtomicInteger counter = new AtomicInteger();
   counter.incrementAndGet();
   ```

3. **Sử dụng `ReentrantLock`:**
   - Sử dụng khóa để đồng bộ hóa truy cập tài nguyên dùng chung.
   ```java
   ReentrantLock lock = new ReentrantLock();
   lock.lock();
   try {
       counter++;
   } finally {
       lock.unlock();
   }
   ```

---

## **Tóm tắt cách giải quyết:**

| Vấn đề           | Nguyên nhân chính                          | Cách giải quyết chính                                        |
|-------------------|-------------------------------------------|-------------------------------------------------------------|
| **Deadlocks**     | Chờ đợi tài nguyên mà luồng khác đang giữ | Thứ tự cố định, timeout, hoặc sử dụng `ReentrantLock`.      |
| **Livelocks**     | Các luồng nhượng quyền cho nhau mãi mãi   | Giới hạn số lần lặp, ưu tiên cố định, hoặc arbitration.     |
| **Race Conditions** | Cạnh tranh truy cập tài nguyên dùng chung | Đồng bộ hóa với `synchronized`, `Atomic` classes, hoặc lock.|

---

### **Kết luận:**
Để đảm bảo concurrency an toàn, bạn cần áp dụng các biện pháp đồng bộ hóa và quản lý luồng phù hợp. Trong thực tế, `java.util.concurrent` cung cấp rất nhiều công cụ để giải quyết các vấn đề này một cách hiệu quả.


Object.wait(), Object.notify(), Thread.join()

