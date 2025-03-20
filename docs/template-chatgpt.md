Dịch nội dung câu hỏi, giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau: 

A programmer is using the following class for wrapping objects and passing it around to multiple threads. Which of the given statements regarding this class are correct?

public class DataObjectWrapper
{
   private final Object obj;

   public DataObjectWrapper(Object pObj){ obj = pObj; }

   public Object getObject() { return obj; }
}
Select all correct options:
Objects of this class are thread safe but the objects wrapped by this class are not thread safe.
Objects of this class are thread safe but you cannot say anything about the objects wrapped by this class.
Objects of this class are not thread safe.
Objects of this class as well as the objects wrapped by this class are thread safe.
None of these.
