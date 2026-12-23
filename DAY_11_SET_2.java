
import java.util.Scanner;

public class UtilityBilling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter category (domestic/commercial/industrial): ");
        String category = sc.nextLine().toLowerCase();

        double fixedCharge = 0;

        switch (category) {
            case "domestic":
                fixedCharge = 50;
                break;
            case "commercial":
                fixedCharge = 150;
                break;
            case "industrial":
                fixedCharge = 300;
                break;
            default:
                System.out.println("Invalid category");
                sc.close();
                return;
        }

        System.out.print("Late payment? (yes/no): ");
        String late = sc.nextLine();

        System.out.print("Online payment? (yes/no): ");
        String online = sc.nextLine();

        double totalBill = 0;

        System.out.println("\n12 MONTH ELECTRICITY BILL");
        System.out.println("--------------------------------");

        for (int month = 1; month <= 12; month++) {

            System.out.print("Enter units for month " + month + ": ");
            int units = sc.nextInt();

            if (units < 0) {
                System.out.println("Invalid units");
                month--;
                continue;
            }

            double energyCharge;

            if (units <= 100) {
                energyCharge = units * 1.50;
            } else if (units <= 200) {
                energyCharge = (100 * 1.50) + ((units - 100) * 2.50);
            } else if (units <= 400) {
                energyCharge = (100 * 1.50) + (100 * 2.50) + ((units - 200) * 4.50);
            } else {
                energyCharge = (100 * 1.50) + (100 * 2.50) + (200 * 4.50) + ((units - 400) * 6.00);
            }

            double bill = energyCharge + fixedCharge;

            if (late.equalsIgnoreCase("yes")) {
                bill = bill + (bill * 0.05);
            }

            if (online.equalsIgnoreCase("yes")) {
                bill = bill - (bill * 0.02);
            }

            System.out.println("Month " + month + ": Units = " + units + ", Bill = Rs. " + bill);

            totalBill = totalBill + bill;
        }

        System.out.println("\nTotal Annual Bill: Rs. " + totalBill);

        int reading;

        do {
            System.out.print("\nEnter meter reading (0 to stop): ");
            reading = sc.nextInt();

            if (reading < 0) {
                System.out.println("Invalid reading");
            } else if (reading != 0) {
                System.out.println("Meter reading recorded: " + reading);
            }

        } while (reading != 0);

        System.out.println("Meter reading process completed.");

        System.out.println("\nPRIMITIVE CASTING");

        int a = 5;
        int b = 2;

        System.out.println("Integer division: " + (a / b));

        double result = (double) a / b;
        System.out.println("Correct division: " + result);

        int max = Integer.MAX_VALUE;
        System.out.println("Overflow: " + (max + 1));

        double value = 15.75;
        int converted = (int) value;
        System.out.println("Double to int: " + converted);

        sc.close();
    }
}
