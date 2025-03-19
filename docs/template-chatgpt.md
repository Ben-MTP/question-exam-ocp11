Dịch nội dung câu hỏi, giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau: 

Given the following interface definition, which definitions are valid?

interface I1{
   void setValue(String s);
   String getValue();
}
Select all correct options:
class A extends I1{
   String s;
   @Override
   void setValue(String val) { s = val; }
   String getValue() { return s; }
}

interface I2 extends I1{
   void analyse();
}

abstract class B implements I1{
   @Override
   int getValue(int i) { return 0; }
}

interface I3 implements I1{
   void perform_work();
}

abstract class B implements I1{
   int getValue(int i) { return 0; }
}
