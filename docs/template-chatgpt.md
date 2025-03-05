Giải thích câu hỏi, phân tích, chọn đán án và giải thích chi tiết từng đáp án sau: 

Consider the following code appearing in the same file:

class Data {
    private int x = 0, y = 0;
    public Data(int x, int y){
        this.x = x; this.y = y;
    }
}
public class TestClass {
    public static void main(String[] args) throws Exception {
        Data d = new Data(1, 1);
        //add code here
    }
}
Which of the following options when applied individually will change the Data object currently referred to by the variable d to contain 2, 2 as values for its data fields?
Select 1 option(s):
Add the following two statements :
d.x = 2;
d.y = 2;

Add the following statement:
d = new Data(2, 2);

Add the following two statements:
d.x += 1;
d.y += 1;

Add the following method to Data class:
public void setValues(int x, int y){
  this.x.setInt(x);   this.y.setInt(y);
}

Then add the following statement:
d.setValues(2, 2);

Add the following method to Data class:
public void setValues(int x, int y){
  this.x = x;   this.y = y;
}

Then add the following statement:
d.setValues(2, 2);
