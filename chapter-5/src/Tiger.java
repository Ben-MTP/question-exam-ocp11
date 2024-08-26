import java.util.Objects;

/**
 * @author manhkm
 * @created 8/16/2024
 * @project question-exam
 * @description:
 */
public class Tiger {
    String name;

    public static void main(String[] args) {
        Tiger t1 = new Tiger();
        Tiger t2 = new Tiger();
        Tiger t3 = t1;
        System.out.println(t1 == t3);
        System.out.println(t1 == t2);
        System.out.println(t1.equals(t2));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tiger tiger = (Tiger) o;
        return Objects.equals(name, tiger.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
