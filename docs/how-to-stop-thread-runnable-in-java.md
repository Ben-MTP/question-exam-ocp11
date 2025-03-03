## Câu hỏi: Có bao nhiêu cách dừng một Thread, Runnable trong Java, hãy giải thích chi tiết và lấy ví dụ minh họa

Trong Java, có nhiều cách để dừng một `Thread` hoặc `Runnable`, nhưng quan trọng là phải làm điều này một cách an toàn để tránh các vấn đề như deadlock hoặc resource leakage. Dưới đây là các cách phổ biến:

---

## **1. Dừng bằng cách sử dụng `interrupt()`**
### 📌 Cách hoạt động:
- Phương thức `interrupt()` được gọi trên một thread để báo hiệu rằng nó nên dừng lại.
- Nếu thread đang ở trạng thái **blocked** (trong `sleep()`, `wait()`, `join()`...), một `InterruptedException` sẽ được ném ra.
- Nếu thread đang chạy, bạn phải kiểm tra `Thread.interrupted()` hoặc `isInterrupted()`.

### ✅ **Ví dụ**
```java
class MyTask implements Runnable {
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                System.out.println("Thread is running...");
                Thread.sleep(1000);  // Có thể bị ngắt khi gọi interrupt()
            } catch (InterruptedException e) {
                System.out.println("Thread is interrupted!");
                Thread.currentThread().interrupt();  // Đặt lại cờ interrupted
                break;
            }
        }
        System.out.println("Thread stopped.");
    }
}

public class InterruptExample {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new MyTask());
        thread.start();

        Thread.sleep(3000);
        thread.interrupt();  // Gửi tín hiệu dừng
    }
}
```
### 🔍 **Giải thích**
- `isInterrupted()` kiểm tra xem thread có bị yêu cầu dừng hay không.
- Khi bị `InterruptedException`, ta gọi lại `interrupt()` để giữ trạng thái bị ngắt.

---

## **2. Dừng bằng cách sử dụng biến cờ (flag)**
### 📌 Cách hoạt động:
- Sử dụng một biến boolean để kiểm soát vòng lặp trong `run()`.
- Khi biến này thay đổi (set `false`), vòng lặp sẽ kết thúc và thread dừng lại.

### ✅ **Ví dụ**
```java
class MyTask implements Runnable {
    private volatile boolean running = true;  // Đảm bảo biến được cập nhật tức thì

    @Override
    public void run() {
        while (running) {
            System.out.println("Thread is running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
        System.out.println("Thread stopped.");
    }

    public void stop() {
        running = false;
    }
}

public class FlagExample {
    public static void main(String[] args) throws InterruptedException {
        MyTask task = new MyTask();
        Thread thread = new Thread(task);
        thread.start();

        Thread.sleep(3000);
        task.stop();  // Gửi tín hiệu dừng bằng cách thay đổi biến flag
    }
}
```
### 🔍 **Giải thích**
- Sử dụng biến `volatile` để đảm bảo các thay đổi được nhìn thấy ngay lập tức bởi các thread khác.
- Đây là cách **an toàn**, không phụ thuộc vào `interrupt()`.

---

## **3. Dừng bằng `ExecutorService.shutdown()` hoặc `shutdownNow()`**
### 📌 Cách hoạt động:
- **`shutdown()`**: Ngăn không cho nhận thêm task, nhưng tiếp tục hoàn thành task hiện tại.
- **`shutdownNow()`**: Dừng ngay lập tức bằng cách gửi `interrupt()` đến tất cả các thread.

### ✅ **Ví dụ**
```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class Task implements Runnable {
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            System.out.println("Task is running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Task interrupted!");
                break;
            }
        }
        System.out.println("Task stopped.");
    }
}

public class ExecutorShutdownExample {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.submit(new Task());

        Thread.sleep(3000);
        executor.shutdownNow();  // Dừng ngay lập tức
        executor.awaitTermination(5, TimeUnit.SECONDS);
    }
}
```
### 🔍 **Giải thích**
- `shutdown()` cho phép thread hoàn thành công việc.
- `shutdownNow()` gửi tín hiệu `interrupt()` và cố gắng dừng ngay lập tức.

---

## **4. Dừng bằng `Future.cancel(true)`**
### 📌 Cách hoạt động:
- Khi sử dụng `ExecutorService.submit()`, ta có thể lấy `Future`.
- Gọi `cancel(true)` sẽ gửi `interrupt()` đến thread đang chạy task.

### ✅ **Ví dụ**
```java
import java.util.concurrent.*;

class Task implements Callable<String> {
    @Override
    public String call() throws Exception {
        while (!Thread.currentThread().isInterrupted()) {
            System.out.println("Task is running...");
            Thread.sleep(1000);
        }
        return "Task completed.";
    }
}

public class FutureCancelExample {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<String> future = executor.submit(new Task());

        Thread.sleep(3000);
        future.cancel(true);  // Gửi tín hiệu interrupt

        executor.shutdown();
    }
}
```
### 🔍 **Giải thích**
- `cancel(true)` gửi `interrupt()` đến thread đang chạy.
- Nếu không xử lý `InterruptedException`, task có thể không dừng.

---

## **5. Dừng bằng cách để thread tự kết thúc (Daemon Thread)**
### 📌 Cách hoạt động:
- Một **daemon thread** sẽ tự động dừng khi tất cả **non-daemon threads** kết thúc.

### ✅ **Ví dụ**
```java
class DaemonTask implements Runnable {
    @Override
    public void run() {
        while (true) {
            System.out.println("Daemon thread running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}

public class DaemonThreadExample {
    public static void main(String[] args) throws InterruptedException {
        Thread daemonThread = new Thread(new DaemonTask());
        daemonThread.setDaemon(true);  // Đặt thread là daemon
        daemonThread.start();

        Thread.sleep(3000);
        System.out.println("Main thread ending...");
    }
}
```
### 🔍 **Giải thích**
- `setDaemon(true)` biến thread thành daemon.
- Khi main thread kết thúc, daemon thread cũng tự động dừng.

---

## **Tóm tắt**
| Cách dừng | Cách hoạt động | Khi nào sử dụng? |
|-----------|---------------|------------------|
| `interrupt()` | Báo hiệu thread dừng, có thể ném `InterruptedException` | Khi thread đang chạy hoặc blocked (sleep, wait, join) |
| Biến `volatile` flag | Dùng biến boolean để thoát vòng lặp | Khi cần kiểm soát logic dừng thread an toàn |
| `ExecutorService.shutdown()` | Dừng thread sau khi hoàn thành task | Khi dùng `ExecutorService` để quản lý thread |
| `ExecutorService.shutdownNow()` | Dừng ngay lập tức bằng cách gọi `interrupt()` | Khi cần dừng khẩn cấp |
| `Future.cancel(true)` | Gửi `interrupt()` đến task đang chạy | Khi sử dụng `ExecutorService.submit()` |
| Daemon Thread | Tự động dừng khi tất cả non-daemon threads kết thúc | Khi chạy background tasks không quan trọng |

---

Bạn có muốn mình làm rõ thêm phương pháp nào không? 🚀