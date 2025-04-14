Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau: 

Consider the following code:

static void doElements(List l) {
    l.add("string"); //1
   System.out.println(l.get(0)); //2
}
Select 1 option(s):
Line //1 will cause the compile to generate "unchecked or unsafe" warning, which can be removed using@SuppressWarnings("unchecked")
Line //2 will cause the compile to generate "unchecked or unsafe" warning, which can be removed using @SuppressWarnings("unsafe")
Both the lines //1 and //2 will cause the compile to generate "unchecked or unsafe" warning, which can be removed using @SuppressWarnings()
Neither of the lines //1 and //2 will cause the compile to generate "unchecked or unsafe" warning.



