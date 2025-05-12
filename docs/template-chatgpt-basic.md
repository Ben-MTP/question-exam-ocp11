Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau. Từ đó đưa ra tips để nhớ dạng câu hỏi này khi làm bài thi OCP Java 11

Given:

List<String> strList = Arrays.asList("a", "aa", "aaa");
Function<String, Integer> f = x->x.length();
Consumer<Integer> c = x->System.out.print("Len:"+x+" ");
Predicate<String> p = x->"".equals(x);
strList.forEach(  *INSERT CODE HERE*  );


What can be inserted in the code above?
Select 1 option(s):
f
c
p
c and p
All of the above.
None of the above.
