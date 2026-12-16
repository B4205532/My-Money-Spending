# My-Money-Spending (個人消費與零用金管理系統)

A Java console application designed to help students manage their fixed monthly living allowance, simulate daily meal budgets, track actual meal expenses, and monitor remaining balances with overspending warnings.

## 1. Features (功能說明)

- **User Authentication (帳號登入驗證):** Requires valid credentials (`B4205532` / `55555`) with a maximum of 5 login attempts before accessing the system.
- **Fixed Monthly Spending Setup (固定每月消費額度設定):** Allows entering the planned monthly spending amount once after login and automatically calculates the daily baseline allowance (`Planned Amount / 30 days`).
- **1. Simulated Meal Spending & Reserve Fund (餐費模擬與預備金計算):**
  - Prompts for the number of meals per day and the estimated cost for each individual meal (`Meal 1`, `Meal 2`, ...).
  - Calculates the 30-day total meal cost and compares it against the fixed monthly spending amount to determine a **Surplus** or **Deficit**.
  - Automatically transfers any monthly surplus into the **Reserve Fund (預備金)**.
- **2. Actual Daily Spending Used & Warning Check (每日實際餐費紀錄與超支警告):**
  - Prompts for the actual number of meals eaten today and the cost of each meal.
  - Compares today's total spending against the usable daily allowance and triggers a **WARNING** if the daily limit is exceeded.
  - Displays the cumulative actual amount spent and the **Remaining Total Balance** immediately after each entry.
- **3. View Asset & Reserve Summary (資產與餘額總覽):** Displays the account ID, planned monthly spending amount, usable daily allowance, total actual spending so far, remaining balance, and total Reserve Fund.

## 2. Project Structure (專案架構)

- `AssetAccount.java`: Encapsulates user credentials, fixed monthly allowance, daily baseline calculation, actual spending accumulation, and Reserve Fund management (`private` fields, constructors, getters, and `static` authentication/constants).
- `Main.java`: Handles user login, menu navigation (`switch`), dynamic meal input loops (`for`), exception handling (`try-catch` for invalid inputs), and formatted console output.

## 3. Environment & How to Run (執行環境與方式)

- **Language & JDK:** Java (JDK 14 or higher recommended, tested on OpenJDK 27).
- **Run via IDE (IntelliJ IDEA / Eclipse):**
  1. Place `AssetAccount.java` and `Main.java` in the `src` folder.
  2. Run `Main.java`.
- **Run via Terminal:**
  ```bash
  javac AssetAccount.java Main.java
  java Main
