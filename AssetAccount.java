public class AssetAccount {
    private static final String VALID_USERNAME = "B4205532";
    private static final String VALID_PASSWORD = "55555";
    private static final int DEFAULT_DAYS_IN_MONTH = 30;

    private final String username;
    private final double monthlyLivingAllowance;
    private final int daysInMonth;
    private double reserveFund;
    private double totalActualSpent;

    public AssetAccount(String username, double monthlyLivingAllowance) {
        if (monthlyLivingAllowance <= 0) {
            throw new IllegalArgumentException("Planned amount must be greater than 0.");
        }
        this.username = username;
        this.monthlyLivingAllowance = monthlyLivingAllowance;
        this.daysInMonth = DEFAULT_DAYS_IN_MONTH;
        this.reserveFund = 0.0;
        this.totalActualSpent = 0.0;
    }

    public static boolean authenticate(String inputUser, String inputPass) {
        return VALID_USERNAME.equals(inputUser) && VALID_PASSWORD.equals(inputPass);
    }

    public String getUsername() {
        return username;
    }

    public double getMonthlyLivingAllowance() {
        return monthlyLivingAllowance;
    }

    public int getDaysInMonth() {
        return daysInMonth;
    }

    public double getDailyAllowance() {
        return monthlyLivingAllowance / daysInMonth;
    }

    public double getReserveFund() {
        return reserveFund;
    }

    public void addToReserveFund(double amount) {
        if (amount > 0) {
            this.reserveFund += amount;
        }
    }

    public double getTotalActualSpent() {
        return totalActualSpent;
    }

    public void addActualSpent(double amount) {
        if (amount >= 0) {
            this.totalActualSpent += amount;
        }
    }
}
