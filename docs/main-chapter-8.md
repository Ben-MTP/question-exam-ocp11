**Chapter 8: Class Design** trong chương trình OCP Java 11 là một chủ đề quan trọng, giúp bạn hiểu cách tạo và sử dụng các lớp (class) và các phương thức (methods) trong Java. Dưới đây là chi tiết về các core-concept chính trong chương này, cùng với các ví dụ minh họa:

### 1. Creating and Using Methods
#### a. **Create Methods and Constructors with Arguments and Return Values**
- **Method:** Một phương thức là một đoạn mã thực thi một nhiệm vụ cụ thể. Khi tạo một phương thức, bạn có thể định nghĩa các tham số (arguments) và giá trị trả về (return values).
- **Constructor:** Constructor là một phương thức đặc biệt được sử dụng để khởi tạo đối tượng (object) của một lớp. Constructor có thể có tham số nhưng không có giá trị trả về.

**Ví dụ:**
```java
class Animal {
    String name;
    
    // Constructor with an argument
    Animal(String name) {
        this.name = name;
    }

    // Method with arguments and return value
    String makeSound(String sound) {
        return name + " says " + sound;
    }
}

public class Main {
    public static void main(String[] args) {
        Animal dog = new Animal("Dog");
        System.out.println(dog.makeSound("Woof"));
    }
}
```
**Explanation:** Trong ví dụ này, `Animal` có một constructor nhận một tham số `name` và một phương thức `makeSound` nhận một chuỗi âm thanh và trả về một chuỗi kết hợp giữa tên của động vật và âm thanh mà nó tạo ra.

### 2. Reusing Implementations Through Inheritance
#### a. **Create and Use Subclasses and Superclasses**
- **Superclass:** Lớp cha (superclass) là lớp mà từ đó các lớp con (subclass) kế thừa các thuộc tính và phương thức.
- **Subclass:** Lớp con (subclass) là lớp kế thừa từ lớp cha và có thể mở rộng hoặc thay đổi hành vi của lớp cha.

**Ví dụ:**
```java
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat(); // Inherited method from superclass
        dog.bark(); // Method specific to subclass
    }
}
```
**Explanation:** Ở đây, `Dog` là một subclass của `Animal` và kế thừa phương thức `eat` từ `Animal`. `Dog` cũng có thể thêm phương thức mới như `bark`.

#### b. **Enable Polymorphism by Overriding Methods**
- **Overriding:** Overriding là hành vi định nghĩa lại một phương thức của superclass trong subclass để cung cấp một triển khai cụ thể hơn.

**Ví dụ:**
```java
class Animal {
    void makeSound() {
        System.out.println("This animal makes a sound.");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("The dog barks.");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal myAnimal = new Dog(); // Polymorphism
        myAnimal.makeSound(); // Calls the overridden method in Dog
    }
}
```
**Explanation:** Phương thức `makeSound` trong `Dog` override lại phương thức trong `Animal`. Khi gọi `makeSound` từ một biến có kiểu `Animal`, nhưng chứa một đối tượng `Dog`, phương thức của `Dog` sẽ được gọi (polymorphism).

#### c. **Utilize Polymorphism to Cast and Call Methods, Differentiating Object Type Versus Reference Type**
- **Object Type vs Reference Type:** Kiểu đối tượng (object type) là kiểu của đối tượng thực tế mà biến đang tham chiếu, trong khi kiểu tham chiếu (reference type) là kiểu của biến.

**Ví dụ:**
```java
class Animal {
    void makeSound() {
        System.out.println("This animal makes a sound.");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("The dog barks.");
    }
    
    void fetch() {
        System.out.println("The dog fetches the ball.");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal myAnimal = new Dog(); // Reference type is Animal, object type is Dog
        myAnimal.makeSound(); // Calls Dog's overridden method

        // To call a method specific to Dog, casting is needed
        if (myAnimal instanceof Dog) {
            Dog myDog = (Dog) myAnimal;
            myDog.fetch(); // Now you can call Dog's specific methods
        }
    }
}
```
**Explanation:** Ở đây, `myAnimal` là một biến kiểu `Animal` nhưng chứa đối tượng `Dog`. Phương thức `makeSound` của `Dog` được gọi vì phương thức này được override. Để gọi phương thức cụ thể của `Dog`, bạn cần phải ép kiểu (casting).

### 3. Distinguish Overloading, Overriding, and Hiding
- **Overloading:** Overloading là việc tạo nhiều phương thức cùng tên nhưng khác tham số trong cùng một lớp.
- **Overriding:** Overriding là việc định nghĩa lại phương thức của superclass trong subclass.
- **Hiding:** Hiding xảy ra khi một phương thức hoặc thuộc tính tĩnh (static) trong subclass che khuất (hide) phương thức hoặc thuộc tính tĩnh trong superclass.

**Ví dụ:**
```java
class Animal {
    static void staticMethod() {
        System.out.println("Animal static method.");
    }

    void eat() {
        System.out.println("This animal eats food.");
    }

    void makeSound(String sound) { // Overloading with different parameter
        System.out.println("This animal makes a " + sound + " sound.");
    }
}

class Dog extends Animal {
    static void staticMethod() { // Hiding the static method
        System.out.println("Dog static method.");
    }

    @Override
    void eat() { // Overriding eat method
        System.out.println("The dog eats kibble.");
    }

    void makeSound() { // Overloading with no parameter
        System.out.println("The dog barks.");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.eat(); // Overridden method
        myDog.makeSound(); // Overloaded method
        myDog.makeSound("woof"); // Overloaded method with parameter
        Dog.staticMethod(); // Hiding: Calls Dog's static method
        Animal.staticMethod(); // Calls Animal's static method
    }
}
```
**Explanation:** 
- Overloading: `makeSound` được overload trong `Dog` với một phiên bản không có tham số và một phiên bản trong `Animal` với một tham số.
- Overriding: `eat` được override trong `Dog`.
- Hiding: `staticMethod` trong `Dog` che khuất `staticMethod` trong `Animal`. Các phương thức static bị che khuất không thể bị override mà chỉ có thể bị hidden.