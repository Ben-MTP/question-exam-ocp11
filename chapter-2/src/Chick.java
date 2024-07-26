public class Chick {
    private String name = "Fluffy";
    private double annoyingButLegal = 1_00_0.0_0;
    private double reallyUgly = 1______________2;
    private String _name;
    private String $name;
    //    private String 1name;   // Not compile
    private String __;

    public Chick() {
        name = "Tiny";
        System.out.println("Setting constructor");
    }

    static {
        System.out.println("Setting normal");
//        System.out.println(name);
    }

    static {
        System.out.println("Setting field");
    }

    public void testVar() {
        var apples = (short) 10;
        apples = (byte) 5;
//        apples = 1_000_000; // DOES NOT COMPILE
    }

    public void scopeVar() {
        var name = "ManhKM";
        name = null;
    }

    public static void main(String[] args) {
        Chick chick = new Chick();
        System.out.println(chick.name);
    }
}
