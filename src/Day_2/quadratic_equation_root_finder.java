package Day_2;

import java.util.Scanner;

public class quadratic_equation_root_finder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter coefficients a, b, and c of the quadratic equation (ax^2 + bx + c = 0):");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double discriminant = b * b - 4 * a * c;

        System.out.printf("Discriminant: %.2f | ", discriminant);

        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);

            System.out.println("Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);

        } else if (discriminant == 0) {
            double root = -b / (2 * a);

            System.out.println("Nature: Equal Real Roots");
            System.out.printf("Root: %.2f%n", root);

        } else {
            System.out.println("Nature: Complex (No Real Roots)");
        }

    }
}
