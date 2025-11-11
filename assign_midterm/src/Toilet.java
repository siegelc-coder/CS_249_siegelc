public class Toilet {
    private double gpf = 3.7;

    // Constructors
    public Toilet() { }
    public Toilet(double gpf) {
        this.gpf = gpf;
    }

    // Methods
    public double flush(int cnt) {
        return gpf * cnt;
    }

    public static double computeGallons(int iter, double gallons) {
        return iter * gallons;
    }

    // Optional main for testing
    public static void main(String[] args) {
        Toilet privy = new Toilet(9.1);
        System.out.println(privy.flush(27));
        System.out.println(Toilet.computeGallons(30, 4.2));
    }
}


