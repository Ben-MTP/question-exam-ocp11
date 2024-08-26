**Chapter 9: Advanced Class Design** trong chương trình OCP Java 11 tập trung vào các khía cạnh nâng cao của việc thiết kế lớp trong Java, đặc biệt là sử dụng kế thừa và interfaces để tái sử dụng mã và xây dựng các hệ thống phức tạp hơn. Dưới đây là các core-concept chính trong chương này cùng với các ví dụ minh họa:

### 1. Reusing Implementations Through Inheritance
#### a. **Create and Extend Abstract Classes**
- **Abstract Class:** Một abstract class là một lớp không thể được khởi tạo trực tiếp và có thể chứa các phương thức abstract (không có thân phương thức) cũng như các phương thức có triển khai. Nó được sử dụng làm cơ sở cho các lớp con (subclass) khác kế thừa và triển khai các phương thức abstract đó.

**Ví dụ:**
```java
abstract class Animal {
    String name;
    
    // Abstract method (no implementation)
    abstract void makeSound();

    // Concrete method (with implementation)
    void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

class Dog extends Animal {
    
    Dog(String name) {
        this.name = name;
    }

    // Implementing the abstract method
    @Override
    void makeSound() {
        System.out.println(name + " barks.");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy");
        dog.makeSound(); // Calls implemented method in Dog
        dog.sleep(); // Calls inherited method from Animal
    }
}
```
**Explanation:** `Animal` là một abstract class với một phương thức abstract `makeSound` và một phương thức cụ thể `sleep`. Lớp `Dog` mở rộng `Animal` và triển khai phương thức `makeSound`. Điều này cho phép lớp con kế thừa các đặc tính của lớp cha nhưng vẫn có thể tùy chỉnh hành vi cụ thể của nó.

### 2. Programming Abstractly Through Interfaces
#### a. **Create and Implement Interfaces**
- **Interface:** Interface là một tập hợp các phương thức abstract (từ Java 8, nó có thể chứa cả phương thức default và static) mà bất kỳ lớp nào triển khai (implement) nó phải cung cấp triển khai cho các phương thức đó. Interface là cách để lập trình một cách trừu tượng, cho phép các lớp khác nhau triển khai cùng một tập hợp phương thức.

**Ví dụ:**
```java
interface Animal {
    void makeSound(); // Abstract method

    default void sleep() { // Default method with implementation
        System.out.println("This animal is sleeping.");
    }
}

class Dog implements Animal {
    
    @Override
    public void makeSound() {
        System.out.println("Dog barks.");
    }

    // Dog can use the default method from the interface or override it
}

class Cat implements Animal {
    
    @Override
    public void makeSound() {
        System.out.println("Cat meows.");
    }

    @Override
    public void sleep() { // Overriding default method
        System.out.println("Cat sleeps in the sun.");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.makeSound(); // Calls Dog's implementation
        dog.sleep(); // Uses default method from Animal interface

        Cat cat = new Cat();
        cat.makeSound(); // Calls Cat's implementation
        cat.sleep(); // Calls Cat's overridden method
    }
}
```
**Explanation:** Interface `Animal` định nghĩa phương thức `makeSound` và một phương thức mặc định `sleep`. Các lớp `Dog` và `Cat` triển khai interface `Animal` và cung cấp các triển khai cụ thể cho `makeSound`. `Cat` cũng override phương thức mặc định `sleep`.

#### b. **Distinguish Class Inheritance from Interface Inheritance Including Abstract Classes**
- **Class Inheritance (Kế thừa từ Lớp):** Một lớp con kế thừa từ một lớp cha, chỉ có thể kế thừa từ một lớp cha duy nhất (single inheritance). Các lớp con có thể mở rộng hoặc override các phương thức của lớp cha.
- **Interface Inheritance (Kế thừa từ Interface):** Một lớp có thể triển khai nhiều interface (multiple inheritance). Các lớp triển khai interface phải cung cấp triển khai cho tất cả các phương thức abstract của interface. 
- **Abstract Class vs. Interface:** Abstract class có thể chứa cả phương thức abstract và cụ thể, nhưng một lớp chỉ có thể kế thừa từ một abstract class. Interface chỉ có thể chứa phương thức abstract (và các phương thức default, static từ Java 8 trở đi) và một lớp có thể triển khai nhiều interface.

**Ví dụ:**
```java
abstract class Animal {
    abstract void eat();
}

interface Pet {
    void play();
}

class Dog extends Animal implements Pet {
    
    @Override
    void eat() {
        System.out.println("Dog eats kibble.");
    }

    @Override
    public void play() {
        System.out.println("Dog plays fetch.");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat(); // Calls overridden method from abstract class
        dog.play(); // Calls implemented method from interface
    }
}
```
**Explanation:** Ở đây, `Dog` kế thừa từ abstract class `Animal` và triển khai interface `Pet`. `Dog` phải triển khai phương thức abstract `eat` từ `Animal` và phương thức `play` từ `Pet`. Sự khác biệt chính là `Dog` có thể triển khai nhiều interface, nhưng chỉ có thể kế thừa từ một abstract class.