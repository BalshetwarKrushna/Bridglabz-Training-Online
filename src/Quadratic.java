public class Quadratic {
    public static void main(String[] args) {

        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);

        int d = 0;

        if (a != 0) {
            d = b * b - 4 * a * c;
        }
        else {
            System.out.println("Not a quadratic equation");
            return;
        }

        System.out.printf("Discriminant: %.2f | ", (double) d);

        if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2.0 * a);
            double root2 = (-b - Math.sqrt(d)) / (2.0 * a);

            System.out.println("Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f | Root 2: %.2f", root1, root2);
        }
        else if (d == 0) {
            double root = -b / (2.0 * a);

            System.out.println("Nature: Repeated Real Root");
            System.out.printf("Root: %.2f", root);
        }
        else {
            System.out.println("Nature: Complex (No Real Roots)");
        }
    }
}