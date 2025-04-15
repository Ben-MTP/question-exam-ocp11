Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau: 

Given:

Path p  = Paths.get("c:\\temp\\out");
try{
    var b = Files.deleteIfExists(p);
    System.out.println(b);
}catch(Exception e){
    e.printStackTrace();
}

Identify correct statements.
Select 1 option(s):
It will print "c:\temp\out" if the file referred to by p is not deleted for any reason.
It will print an exception stack trace if p refers to a directory instead of a file.
It will print an exception stack trace if p refers to an empty file or a non-empty directory.
It will print an exception stack trace the file referred to by p cannot be deleted due to lack of appropriate file permissions.
It will print true if p refers to an empty directory.
