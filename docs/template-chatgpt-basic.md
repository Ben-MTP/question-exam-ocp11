Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau: 

What will be the output?

        var ca = new char[]{'a', 'b', 'c', 'd'};
        var i = 0;
        for(var c : ca){
            switch(c){
                case 'a' : i++;
                case 'b' : ++i;
                case 'c'|'d' : i++;
            }
        }
        System.out.println("i = "+i);
Select all correct options:
Compilation failure
i = 5
i = 6
i = 7

