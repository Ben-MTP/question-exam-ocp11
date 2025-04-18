Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau: 

What will be the output of the following program:

public class TestClass{
   public static void main(String args[]){
      try{
         m1();
      }catch(IndexOutOfBoundsException e){
         System.out.println("1");
         throw new NullPointerException();
      }catch(NullPointerException e){
         System.out.println("2");
         return;
      }catch (Exception e) {
         System.out.println("3");
      }finally{
         System.out.println("4");
      }
      System.out.println("END");
   }

   static void m1(){
      System.out.println("m1 Starts");
      throw new IndexOutOfBoundsException( "Big Bang " );
   }
}
Select 3 option(s):
The program will print m1 Starts.
The program will print m1 Starts, 1 and 4, in that order.
The program will print m1 Starts, 1 and 2, in that order.
The program will print m1 Starts, 1, 2 and 4 in that order.
END will not be printed.
