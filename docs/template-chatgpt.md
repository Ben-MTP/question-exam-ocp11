Giải thích câu hỏi, phân tích, chọn đán án và giải thích chi tiết từng đáp án sau: 

Which of the following code fragments correctly executes the blog(String data) method of a blogging service that implements api.Blogger interface assuming that you already have a reference to the loader for this service?
Assume that data refers to the data that needs to be blogged.
Select 2 option(s):
try{
    Iterator<Blogger> bi = loader.iterator();
    while(bi.hasNext()){
        Blogger b = bi.next();
        b.blog(data);
    }
}catch(ServiceConfigurationError e){ }

try{
    Iterator<Blogger> bi = loader.services();
    while(bi.hasNext()){
        Blogger b = bi.next();
        b.blog(data);
    }
}catch(ServiceConfigurationError e){ }

for(Blogger b : loader.services()){
     b.blog(data);
}

try{
    Blogger b = loader.getService();
    b.blog(data);
}catch(ServiceConfigurationError e){ }

loader.blog(data);

for (Blogger b : loader){
    b.blog("Hello from textbook");
}

