public class Q21Bear {
    private Q21Bear pandaBear;

    protected void finalize() {
    }

    private void roar(Q21Bear b) {
        pandaBear = b;
    }

    public static void main(String[] args) {
        Q21Bear browBear = new Q21Bear();
        Q21Bear polarBear = new Q21Bear();

        browBear.roar(polarBear);
        polarBear = null;
        browBear = null;

        System.gc();
    }
}
