### **Lock Framework trong Java**

Lock Framework trong Java được giới thiệu trong gói `java.util.concurrent.locks`, nhằm cung cấp cơ chế đồng bộ tiên tiến hơn so với `synchronized`. Framework này giải quyết các bài toán phức tạp về bất đồng bộ trong môi trường đa luồng, đồng thời cung cấp tính linh hoạt và hiệu suất tốt hơn.

Dưới đây là các thành phần chính và cách sử dụng chi tiết:

---

### **1. ReentrantLock**
`ReentrantLock` là một khóa có thể được "nắm giữ" bởi cùng một luồng nhiều lần mà không xảy ra deadlock (khóa lặp lại).

#### **Cách sử dụng:**
```java
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class SharedResource {
    private int counter = 0;
    private final Lock lock = new ReentrantLock();

    public void increment() {
        lock.lock();
        try {
            counter++;
            System.out.println(Thread.currentThread().getName() + " incremented counter to " + counter);
        } finally {
            lock.unlock();
        }
    }

    public int getCounter() {
        return counter;
    }
}

public class ReentrantLockExample {
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();
        Thread t1 = new Thread(resource::increment, "Thread-1");
        Thread t2 = new Thread(resource::increment, "Thread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Counter: " + resource.getCounter());
    }
}
```

#### **Ưu điểm:**
- Cung cấp tính năng "khóa có thể lặp lại" (reentrant lock).
- Linh hoạt hơn `synchronized`, cho phép thử khóa (`tryLock`) hoặc chờ khóa trong một khoảng thời gian cụ thể.
- Hỗ trợ công bằng (fairness), đảm bảo luồng nào chờ lâu hơn sẽ có cơ hội được thực thi trước.

#### **Nhược điểm:**
- Phải gọi `lock.unlock()` trong khối `finally`, nếu không sẽ gây ra deadlock.
- Phức tạp hơn `synchronized`.

#### **Tình huống sử dụng:**
- Khi cần kiểm soát chặt chẽ thời gian chờ khóa hoặc cần tính công bằng giữa các luồng.

---

### **2. ReadWriteLock**
`ReadWriteLock` cung cấp hai loại khóa:
- **Read Lock**: Nhiều luồng có thể đọc đồng thời.
- **Write Lock**: Chỉ có một luồng có thể ghi, và không luồng nào được đọc khi có luồng ghi.

#### **Cách sử dụng:**
```java
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class SharedData {
    private int data = 0;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    public void write(int value) {
        lock.writeLock().lock();
        try {
            data = value;
            System.out.println(Thread.currentThread().getName() + " wrote: " + value);
        } finally {
            lock.writeLock().unlock();
        }
    }

    public int read() {
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " read: " + data);
            return data;
        } finally {
            lock.readLock().unlock();
        }
    }
}

public class ReadWriteLockExample {
    public static void main(String[] args) {
        SharedData sharedData = new SharedData();

        // Writer
        new Thread(() -> sharedData.write(42), "Writer").start();

        // Readers
        new Thread(() -> sharedData.read(), "Reader-1").start();
        new Thread(() -> sharedData.read(), "Reader-2").start();
    }
}
```

#### **Ưu điểm:**
- Cải thiện hiệu suất khi có nhiều luồng đọc và ít luồng ghi.
- Phân tách rõ ràng quyền đọc và ghi, giảm nguy cơ lỗi.

#### **Nhược điểm:**
- Khó sử dụng khi có nhiều trạng thái hoặc luồng đọc-ghi phức tạp.
- Gây ra "đói" nếu có quá nhiều luồng đọc mà không ưu tiên luồng ghi.

#### **Tình huống sử dụng:**
- Khi có nhiều luồng chỉ đọc dữ liệu (ví dụ: hệ thống cache).
- Khi cần phân tách rõ ràng giữa quyền đọc và ghi.

---

### **3. StampedLock**
`StampedLock` là một cải tiến so với `ReadWriteLock`, cho phép khóa trong chế độ tối ưu (`optimistic read`). Điều này giúp giảm overhead trong trường hợp không có tranh chấp tài nguyên.

#### **Cách sử dụng:**
```java
import java.util.concurrent.locks.StampedLock;

class SharedResourceStamped {
    private int value = 0;
    private final StampedLock lock = new StampedLock();

    public int read() {
        long stamp = lock.tryOptimisticRead();
        int result = value;
        if (!lock.validate(stamp)) {
            stamp = lock.readLock();
            try {
                result = value;
            } finally {
                lock.unlockRead(stamp);
            }
        }
        return result;
    }

    public void write(int newValue) {
        long stamp = lock.writeLock();
        try {
            value = newValue;
        } finally {
            lock.unlockWrite(stamp);
        }
    }
}

public class StampedLockExample {
    public static void main(String[] args) {
        SharedResourceStamped resource = new SharedResourceStamped();

        // Writer thread
        new Thread(() -> resource.write(100), "Writer").start();

        // Reader thread
        new Thread(() -> {
            int value = resource.read();
            System.out.println("Read value: " + value);
        }, "Reader").start();
    }
}
```

#### **Ưu điểm:**
- Hỗ trợ đọc lạc quan (optimistic read), giảm overhead khi không có ghi.
- Hiệu suất cao trong các tình huống đọc ghi bất đối xứng.

#### **Nhược điểm:**
- Khó sử dụng và dễ gây lỗi nếu không xử lý cẩn thận.
- Không hỗ trợ "công bằng".

#### **Tình huống sử dụng:**
- Khi có nhiều luồng đọc và rất ít luồng ghi, chẳng hạn như trong hệ thống phân tích log.

---

### **4. Condition**
`Condition` được sử dụng cùng với `Lock` để kiểm soát nhiều điều kiện chờ (như `wait`, `notify` trong `Object`).

#### **Cách sử dụng:**
```java
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class BoundedBuffer {
    private final int[] buffer;
    private int count = 0, putIndex = 0, takeIndex = 0;
    private final Lock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public BoundedBuffer(int size) {
        buffer = new int[size];
    }

    public void put(int value) throws InterruptedException {
        lock.lock();
        try {
            while (count == buffer.length) {
                notFull.await();
            }
            buffer[putIndex] = value;
            putIndex = (putIndex + 1) % buffer.length;
            count++;
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    public int take() throws InterruptedException {
        lock.lock();
        try {
            while (count == 0) {
                notEmpty.await();
            }
            int value = buffer[takeIndex];
            takeIndex = (takeIndex + 1) % buffer.length;
            count--;
            notFull.signal();
            return value;
        } finally {
            lock.unlock();
        }
    }
}
```

#### **Ưu điểm:**
- Linh hoạt hơn `wait` và `notify`.
- Hỗ trợ nhiều điều kiện chờ.

#### **Nhược điểm:**
- Yêu cầu quản lý khóa phức tạp hơn.

#### **Tình huống sử dụng:**
- Sử dụng trong các bài toán sản xuất-tiêu thụ (producer-consumer).

---

### **So sánh các phương pháp Lock**
| Phương pháp       | Hiệu suất | Độ phức tạp | Tình huống phù hợp            |
|--------------------|-----------|-------------|--------------------------------|
| `ReentrantLock`    | Cao       | Trung bình  | Bài toán đồng bộ đơn giản.    |
| `ReadWriteLock`    | Cao       | Trung bình  | Nhiều luồng đọc, ít luồng ghi.|
| `StampedLock`      | Rất cao   | Cao         | Đọc-ghi bất đối xứng.         |
| `Condition`        | Trung bình| Cao         | Điều kiện chờ cụ thể.         |

Hãy lựa chọn công cụ phù hợp tùy vào bài toán thực tế để đạt được hiệu suất tối ưu!