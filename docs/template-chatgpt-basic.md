Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau. Từ đó đưa ra tips để nhớ dạng câu hỏi này khi làm bài thi OCP Java 11

Consider the contents of following two files:

//In file A.java
package a;
public class A{
   A(){ }
   public void  print(){ System.out.println("A"); }
}

//In file B.java
package b;
import a.*;
public class B extends A{
   B(){ }
   public void  print(){ System.out.println("B"); }
   public static void main(String[] args){
      new B();
   }
}


What will be printed when you try to compile and run class B?
Select 1 option(s):
It will print A.
It will print B.
It will not compile.
It will compile but will not run.
None of the above.
