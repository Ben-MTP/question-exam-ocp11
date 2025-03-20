Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau: 

Identify the correct statements about the following code -

IntStream is1 = IntStream.of(1, 3, 5);  //1
OptionalDouble x = is1.filter(i->i%2 == 0).average(); //2
System.out.println(x); //3

IntStream is2 = IntStream.of(2, 4, 6); //4
int y = is2.filter( i->i%2 != 0 ).sum(); //5
System.out.println(y); //6

Select all correct options:
Compilation failure only at //2
Compilation failure only at //5
Compilation failure at //2 and //5
Successful compilation

