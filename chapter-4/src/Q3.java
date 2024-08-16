import java.util.ArrayList;
import java.util.List;

/**
 * @author manhkm
 * @created 8/12/2024
 * @project question-exam
 * @description:
 */
public class Q3 {
    public static void main(String[] args) {
        List<Integer> myFavoriteNumbers = new ArrayList<>();
        myFavoriteNumbers.add(10);
        myFavoriteNumbers.add(14);

        for (var a : myFavoriteNumbers) {
            System.out.println(a + ", ");
            break;
        }

        for (int b : myFavoriteNumbers) {
            continue;
//            System.out.println(b + ", ");
        }

        for (Object c : myFavoriteNumbers)
            System.out.println(c + ", ");
    }
}
