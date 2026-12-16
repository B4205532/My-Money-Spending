import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final int MAX_LOGIN_ATTEMPTS = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!login(scanner)) {
            System.out.println("Too many failed login attempts. Exiting program.");
            scanner.close();
            return;
        }

        AssetAccount account = setupPlannedSpending(scanner);
        System.out.printf("Login successful! Planned monthly spending: %.2f | Daily baseline: %.2f%n%n",
                account.getMonthlyLivingAllowance(), account.getDailyAllowance());

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose an option (1-4): ");

            switch (choice) {
                case 1 -> simulateMealAllowance(scanner, account);
                case 2 -> recordDailyActualSpending(scanner, account);
                case 3 -> showAssetSummary(account);
                case 4 -> {
                    running = false;
                    System.out.println("Program exited. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please enter a number from 1 to 4.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static boolean login(Scanner scanner) {
        System.out.println("=== PERSONAL ASSET & ALLOWANCE SYSTEM ===");
        int attempts = 0;
        while (attempts < MAX_LOGIN_ATTEMPTS) {
            System.out.print("Enter username: ");
            String user = scanner.nextLine().trim();

            System.out.print("Enter password: ");
            String pass = scanner.nextLine().trim();

            if (AssetAccount.authenticate(user, pass)) {
                return true;
            }

            attempts++;
            int remaining = MAX_LOGIN_ATTEMPTS - attempts;
            System.out.println("Invalid username or password. Remaining attempts: " + remaining);
        }
        return false;
    }

    private static AssetAccount setupPlannedSpending(Scanner scanner) {
        System.out.println("--- PLANNED SPENDING SETUP ---");
        while (true) {
            double plannedAmount = readDouble(scanner, "Enter amount to spend: ");
            try {
                return new AssetAccount("B4205532", plannedAmount);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("=== MAIN MENU ===");
        System.out.println("1. Simulated Meal Spending & Surplus/Deficit");
        System.out.println("2. Actual Daily Spending Used & Warning Check");
        System.out.println("3. View Asset & Reserve Summary");
        System.out.println("4. Exit");
    }

    private static void simulateMealAllowance(Scanner scanner, AssetAccount account) {
        System.out.println("--- 1. SIMULATED MEAL SPENDING ---");
        int mealsPerDay = readNonNegativeInt(scanner, "Enter number of meals per day: ");
        double[] mealCosts = new double[mealsPerDay];

        double dailyMealCost = 0.0;
        for (int i = 0; i < mealsPerDay; i++) {
            mealCosts[i] = readNonNegativeDouble(scanner, "Enter cost for Meal " + (i + 1) + ": ");
            dailyMealCost += mealCosts[i];
        }

        double monthlyMealCost = dailyMealCost * account.getDaysInMonth();
        double monthlyBalance = account.getMonthlyLivingAllowance() - monthlyMealCost;

        if (monthlyBalance > 0) {
            account.addToReserveFund(monthlyBalance);
            System.out.printf("If you spend %.2f per day for %d days (%.2f total), surplus is: %.2f%n",
                    dailyMealCost, account.getDaysInMonth(), monthlyMealCost, monthlyBalance);
            System.out.printf("Added %.2f to Reserve Fund. Current Reserve Fund: %.2f%n",
                    monthlyBalance, account.getReserveFund());
        } else if (monthlyBalance < 0) {
            System.out.printf("If you spend %.2f per day for %d days (%.2f total), deficit is: %.2f%n",
                    dailyMealCost, account.getDaysInMonth(), monthlyMealCost, Math.abs(monthlyBalance));
            System.out.println("No surplus added to Reserve Fund.");
        } else {
            System.out.printf("If you spend %.2f per day for %d days (%.2f total), balance is: 0.00%n",
                    dailyMealCost, account.getDaysInMonth(), monthlyMealCost);
            System.out.println("No surplus added to Reserve Fund.");
        }
    }

    private static void recordDailyActualSpending(Scanner scanner, AssetAccount account) {
        System.out.println("--- 2. ACTUAL DAILY SPENDING USED ---");
        int actualMeals = readNonNegativeInt(scanner, "Enter actual number of meals eaten today: ");
        double[] actualMealCosts = new double[actualMeals];

        double actualSpent = 0.0;
        for (int i = 0; i < actualMeals; i++) {
            actualMealCosts[i] = readNonNegativeDouble(scanner, "Enter actual cost for Meal " + (i + 1) + ": ");
            actualSpent += actualMealCosts[i];
        }

        account.addActualSpent(actualSpent);
        double dailyLimit = account.getDailyAllowance();
        double diff = actualSpent - dailyLimit;
        double remainingTotalBalance = account.getMonthlyLivingAllowance() - account.getTotalActualSpent();

        System.out.printf("Meals eaten today: %d | Actual used today: %.2f | Usable daily allowance: %.2f%n",
                actualMeals, actualSpent, dailyLimit);

        if (diff > 0) {
            System.out.printf("WARNING: You exceeded today's usable allowance by %.2f!%n", diff);
        } else {
            double remainingToday = Math.abs(diff);
            System.out.printf("Within daily allowance. Remaining usable allowance today: %.2f%n", remainingToday);
        }

        System.out.printf("Total actual used so far: %.2f | Remaining total balance: %.2f%n",
                account.getTotalActualSpent(), remainingTotalBalance);
    }

    private static void showAssetSummary(AssetAccount account) {
        double remainingMonthly = account.getMonthlyLivingAllowance() - account.getTotalActualSpent();
        System.out.println("--- 3. ASSET & ALLOWANCE SUMMARY ---");
        System.out.println("Account: " + account.getUsername());
        System.out.printf("Planned Spending Amount: %.2f%n", account.getMonthlyLivingAllowance());
        System.out.printf("Usable Daily Allowance: %.2f%n", account.getDailyAllowance());
        System.out.printf("Total Actual Used So Far: %.2f%n", account.getTotalActualSpent());
        System.out.printf("Remaining Amount: %.2f%n", remainingMonthly);
        System.out.printf("Reserve Fund (from surplus simulation): %.2f%n", account.getReserveFund());
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static int readNonNegativeInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println("Value cannot be negative. Try again.");
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double readNonNegativeDouble(Scanner scanner, String prompt) {
        while (true) {
            double value = readDouble(scanner, prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println("Amount cannot be negative. Try again.");
        }
    }
}
