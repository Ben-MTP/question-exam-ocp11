/**
 * @author manhkm
 * @created 8/12/2024
 * @project question-exam
 * @description:
 */
public class Q11 {
    public static void main(String[] args) {
        final char a = 'A', e = 'E';
        char grade = 'B';

        switch (grade){
            default:
            case a:
//            case 'B': 'C':System.out.println("great ");
            case 'D':
                System.out.println("good "); break;
            case e:
            case 'F':
                System.out.println("not good");
        }
    }
}
