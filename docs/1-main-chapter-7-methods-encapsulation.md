### Chapter 7: Methods and Encapsulation

#### 1. **Creating and Using Methods**
   - **Create Methods and Constructors with Arguments and Return Values**
     - **Method Declaration:**
       - A method in Java consists of a return type, a method name, a parameter list, and a method body. For example:
         ```java
         public int add(int a, int b) {
             return a + b;
         }
         ```
         - Here, `int` is the return type, `add` is the method name, and `(int a, int b)` are the parameters.
       - Understanding the use of `void` as a return type when no value is returned.

     - **Constructor Declaration:**
       - Constructors initialize objects and do not have a return type. They share the same name as the class. Example:
         ```java
         public class MyClass {
             private int value;

             public MyClass(int value) {
                 this.value = value;
             }
         }
         ```
         - `MyClass(int value)` is a constructor that takes an argument and initializes the `value` field.

     - **Overloading Methods and Constructors:**
       - Overloading allows methods (or constructors) to have the same name but different parameter lists. Example:
         ```java
         public int multiply(int a, int b) {
             return a * b;
         }

         public double multiply(double a, double b) {
             return a * b;
         }
         ```
         - Here, the `multiply` method is overloaded to handle both `int` and `double` types.

   - **Invoke Overloaded Methods:**
     - Understanding how Java determines which overloaded method to call based on the argument types passed.
     - Example:
       ```java
       MyClass obj = new MyClass();
       System.out.println(obj.multiply(2, 3));        // Calls the int version
       System.out.println(obj.multiply(2.0, 3.0));    // Calls the double version
       ```
       - Java uses method signatures (name + parameter list) to distinguish between overloaded methods.

   - **Apply the `static` Keyword to Methods and Fields:**
     - **Static Methods:**
       - Static methods belong to the class, not instances of the class, and can be called without creating an object.
       - Example:
         ```java
         public class MathUtils {
             public static int add(int a, int b) {
                 return a + b;
             }
         }

         int sum = MathUtils.add(5, 10);  // No need to create an instance of MathUtils
         ```
       - Understand that static methods cannot access instance fields or methods directly.

     - **Static Fields:**
       - Static fields are shared among all instances of a class.
       - Example:
         ```java
         public class Counter {
             public static int count = 0;

             public Counter() {
                 count++;
             }
         }

         Counter c1 = new Counter();
         Counter c2 = new Counter();
         System.out.println(Counter.count);  // Output will be 2
         ```
       - Recognize that static fields can be used to maintain shared state or common data across instances.

#### 2. **Applying Encapsulation**
   - **Apply Access Modifiers:**
     - Access modifiers control the visibility of classes, methods, and fields. Key access modifiers include:
       - `private`: Accessible only within the same class.
       - `default` (package-private): Accessible only within the same package.
       - `protected`: Accessible within the same package and by subclasses.
       - `public`: Accessible from anywhere.
     - Example:
       ```java
       public class Account {
           private double balance;

           public double getBalance() {
               return balance;
           }

           public void deposit(double amount) {
               if (amount > 0) {
                   balance += amount;
               }
           }
       }
       ```
       - Here, `balance` is private, so it cannot be accessed directly outside the class. Instead, public methods `getBalance` and `deposit` are used.

   - **Apply Encapsulation Principles to a Class:**
     - **Encapsulation** is the principle of hiding internal details and exposing only necessary components via public methods.
     - Example of encapsulation:
       ```java
       public class Person {
           private String name;
           private int age;

           public String getName() {
               return name;
           }

           public void setName(String name) {
               this.name = name;
           }

           public int getAge() {
               return age;
           }

           public void setAge(int age) {
               if (age > 0) {
                   this.age = age;
               }
           }
       }
       ```
       - In this example, fields `name` and `age` are private, and public getter and setter methods control how they are accessed and modified.
       - This protects the integrity of the object by preventing unauthorized or invalid changes to its state.

### Key Takeaways for the OCP Exam:
- Be able to write and understand methods, constructors, and their overloading with correct access levels.
- Understand the implications of the `static` keyword for both methods and fields.
- Apply encapsulation to design robust, maintainable classes by using access modifiers appropriately.
- Practice by writing and analyzing code snippets to reinforce these concepts and prepare for the types of questions seen in the OCP exam.