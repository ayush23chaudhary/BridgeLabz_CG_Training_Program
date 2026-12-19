package Day_2;

import java.util.Scanner;

public class Hotel_charges_calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter room type (S for Single, D for Double, U for Suite), number of nights, season (Yes/No), weekend (Yes/No), and breakfast (Yes/No):");
        char roomType = sc.next().charAt(0);
        int nights = sc.nextInt();
        String season = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double baseRate = 0;

        if (roomType == 'S') {
            baseRate = 2500;
        } else if (roomType == 'D') {
            baseRate = 4000;
        } else if (roomType == 'U') {
            baseRate = 7000;
        }

        double nightlyRate = baseRate;

        if (season.equalsIgnoreCase("Yes")) {
            nightlyRate *= 1.25;
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            nightlyRate += 500;
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            nightlyRate += 350;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);

    }
}
