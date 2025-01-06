

### Chapter 18: Concurrency – Detailed Explanation with Examples

This chapter focuses on Java concurrency concepts, tools, and techniques, as well as parallel streams for working with multi-threaded and parallel tasks. Here's a breakdown with explanations and code examples.

---

### **1. Create Worker Threads**
#### **1.1 Using `Runnable`**
`Runnable` is a functional interface with a single method, `run()`. It is used to define a task to be executed by a thread.

**Example:**
```java
public class RunnableExample {
    public static void main(String[] args) {
        Runnable task = () -> System.out.println("Task executed by: " + Thread.currentThread().getName());
        Thread thread = new Thread(task);
        thread.start();
    }
}
```

---

#### **1.2 Using `Callable`**
`Callable` is similar to `Runnable` but can return a result and throw exceptions.

**Example:**
```java
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExample {
    public static void main(String[] args) throws Exception {
        Callable<Integer> task = () -> {
            Thread.sleep(1000);
            return 42;
        };

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Integer> future = executor.submit(task);

        System.out.println("Result: " + future.get()); // Blocks until the result is available
        executor.shutdown();
    }
}
```

---

#### **1.3 Using `ExecutorService`**
The `ExecutorService` manages a pool of threads and executes tasks.

**Example:**
```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Runnable task1 = () -> System.out.println("Task 1 executed by: " + Thread.currentThread().getName());
        Runnable task2 = () -> System.out.println("Task 2 executed by: " + Thread.currentThread().getName());

        executor.submit(task1);
        executor.submit(task2);

        executor.shutdown();
    }
}
```

---

### **2. Concurrent Collections and Classes**
#### **2.1 `CyclicBarrier`**
A `CyclicBarrier` synchronizes threads at a common barrier point. It can be reused.

**Example:**
```java
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierExample {
    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(3, () -> System.out.println("All parties are at the barrier!"));

        Runnable task = () -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is waiting");
                barrier.await();
                System.out.println(Thread.currentThread().getName() + " has crossed the barrier");
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t1.start();
        t2.start();
        t3.start();
    }
}
```

---

#### **2.2 `CopyOnWriteArrayList`**
A thread-safe variant of `ArrayList` that creates a new copy of the list on write operations.

**Example:**
```java
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListExample {
    public static void main(String[] args) {
        List<String> list = new CopyOnWriteArrayList<>();
        list.add("A");
        list.add("B");

        for (String s : list) {
            System.out.println(s);
            list.add("C"); // Allowed, as CopyOnWriteArrayList supports concurrent modifications
        }

        System.out.println("Final list: " + list);
    }
}
```

---

### **3. Write Thread-Safe Code**
Thread-safe code ensures data integrity when accessed by multiple threads.

#### **Using `synchronized` Block:**
```java
public class SynchronizedExample {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedExample example = new SynchronizedExample();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) example.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) example.increment();
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Final count: " + example.count);
    }
}
```

---

### **4. Identify Threading Problems**
#### **4.1 Deadlock**
Occurs when two or more threads block each other indefinitely.

**Example:**
```java
public class DeadlockExample {
    private static final Object LOCK1 = new Object();
    private static final Object LOCK2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (LOCK1) {
                System.out.println("Thread 1 acquired LOCK1");
                synchronized (LOCK2) {
                    System.out.println("Thread 1 acquired LOCK2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (LOCK2) {
                System.out.println("Thread 2 acquired LOCK2");
                synchronized (LOCK1) {
                    System.out.println("Thread 2 acquired LOCK1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
```

---

### **5. Parallel Streams**
Parallel streams divide tasks across multiple threads for faster execution.

**Example:**
```java
import java.util.stream.IntStream;

public class ParallelStreamExample {
    public static void main(String[] args) {
        IntStream.range(1, 10).parallel().forEach(i -> {
            System.out.println(Thread.currentThread().getName() + " processed " + i);
        });
    }
}
```

---

### **6. Decomposition and Reduction with Streams**
Decomposition divides tasks, and reduction combines results.

**Example:**
```java
import java.util.Arrays;

public class ReductionExample {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = Arrays.stream(numbers)
                        .parallel()
                        .reduce(0, Integer::sum);

        System.out.println("Sum: " + sum);
    }
}
```

---

### Key Concepts Covered:
- **Concurrency**: `Runnable`, `Callable`, `ExecutorService`, synchronization, thread-safe collections.
- **Threading Problems**: Deadlocks, livelocks.
- **Parallel Streams**: Efficient task execution with decomposition and reduction.

This provides a foundation for concurrency and parallelism in Java, which are essential for building efficient, scalable applications.