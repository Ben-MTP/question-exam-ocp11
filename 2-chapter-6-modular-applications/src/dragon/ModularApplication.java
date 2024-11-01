package dragon;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

/**
 * @author manhkm
 * @created 11/1/2024
 * @project question-exam
 * @description:
 */
public class ModularApplication {
    public static void main(String[] args) {

        List<Unicorn> all = new ArrayList<>();
        int counter = 0;
        for (Unicorn current : ServiceLoader.load(Unicorn.class)) {
            all.add(current);
            System.out.println(counter++);
        }

        System.out.println(all.size());
    }
}
