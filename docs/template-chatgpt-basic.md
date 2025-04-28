Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau. Từ đó đưa ra tips để nhớ dạng câu hỏi này khi làm bài thi OCP Java 11

What will be the contents of d at the end of the following code?

        Deque<Integer> d = new ArrayDeque<>();
        d.push(1);
        d.offerLast(2);
        d.push(3);
        d.peekFirst();
        d.removeLast();
        d.pop();
        System.out.println(d);
Select 1 option(s):
1
2
3
Exception at run time.
It will not compile.
