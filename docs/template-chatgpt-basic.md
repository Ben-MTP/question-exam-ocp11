Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau: 

Given:

import java.util.*;
class Student{ }  

public class TestClass {

   var students = new ArrayList<Student>(); //1

   public static void main(String[] args)  {

       var student  = new Student(); //2

       var allStudents = new ArrayList<>();  //3

       allStudents.add(student); //4
       
       for(var s : allStudents){ //5
          System.out.println(s);
       }
       Student s2 = allStudents.get(0); //6

       var var = "what?"; //7
   }

}
Which lines will cause compilation error?
Select all correct options:
//1
//2
//3
//4
//5
//6
//7
