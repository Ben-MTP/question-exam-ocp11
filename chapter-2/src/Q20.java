public class Q20 {
    int count;

    {
        System.out.print(count + "-");
    }

    {
        count++;
    }

    public Q20() {
        count = 4;
        System.out.print(2 + "-");
    }

    public static void main(String[] args) {
        System.out.print(7 + "-");
        var s = new Q20();
        System.out.print(s.count + "-");
    }
}
