/**
 * @author manhkm
 * @created 8/16/2024
 * @project question-exam
 * @description:
 */
public class DeleteOfStringBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("abcdef");
//        sb.delete(1, 3);
        sb.deleteCharAt(5);
        System.out.println(sb.toString());
    }
}
