
public class LoanEligibility {

    public static void main(String[] args) {

        int approvalLimit = 3;
        int approved = 0;

        String[] names = {
            "Arun", "Bala", "Charan", "Deepak", "Ezhil",
            "Fahim", "Gokul", "Hari", "Irfan", "Jeeva"
        };

        int[] ages = {25, 32, 45, 19, 29, 38, 52, 27, -5, 41};
        double[] incomes = {50000, 60000, 45000, 30000, 70000,
                            40000, 80000, 35000, 50000, 0};
        double[] emis = {15000, 20000, 10000, 5000, 20000,
                         12000, 30000, 10000, 10000, 5000};
        int[] scores = {780, 720, 680, 750, 810, 600, 690, 740, 700, 760};
        String[] jobs = {"Salaried", "Salaried", "Self-employed",
                         "Salaried", "Salaried", "Salaried",
                         "Salaried", "Other", "Salaried", "Salaried"};
        int[] existingLoans = {1, 1, 2, 0, 1, 3, 1, 0, 1, 0};

        System.out.println("Name\tCredit Band\tInterest Rate\tDecision");
        System.out.println("----------------------------------------------------------");

        for (int i = 0; i < names.length; i++) {

            if (ages[i] < 0 || incomes[i] <= 0 ||
                emis[i] < 0 || scores[i] < 300 ||
                scores[i] > 900 || existingLoans[i] < 0) {

                System.out.println(names[i] + " - Invalid Record");
                continue;
            }

            if (approved == approvalLimit) {
                System.out.println("Daily approval limit reached.");
                break;
            }

            boolean eligible = true;

            if (ages[i] < 21 || ages[i] > 60) {
                eligible = false;
            }

            // Income to EMI ratio
            if (emis[i] > incomes[i] * 0.40) {
                eligible = false;
            }

            // Credit score band using standard if-else
            int score = scores[i];
            String creditBand;
            double interestRate;
            String loanProduct;

            if (score >= 750) {
                creditBand = "Excellent";
                interestRate = 8.0;
                loanProduct = "Premium Loan";
            } else if (score >= 700) {
                creditBand = "Good";
                interestRate = 9.0;
                loanProduct = "Standard Loan";
            } else if (score >= 650) {
                creditBand = "Average";
                interestRate = 11.0;
                loanProduct = "Basic Loan";
            } else {
                creditBand = "Poor";
                interestRate = 13.0;
                loanProduct = "Not Eligible";
                eligible = false;
            }

            if (!jobs[i].equals("Salaried") && !jobs[i].equals("Self-employed")) {
                eligible = false;
            }

            if (existingLoans[i] > 2) {
                eligible = false;
            }

            String decision;
            if (eligible) {
                decision = "Approved";
                approved++;
            } else {
                decision = "Rejected";
            }

            System.out.println(names[i] + "\t" + creditBand + "\t\t" + interestRate + "%\t\t" + decision);

            if (eligible) {
                System.out.println("  Product: " + loanProduct);
            }
        }

        System.out.println("\nTotal Approved: " + approved);
    }
}
