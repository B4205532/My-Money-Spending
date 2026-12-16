# My-Money-Spending (個人消費與零用金管理系統)

A Java console application designed to help students manage a fixed monthly living allowance, simulate daily meal budgets, record actual daily meal expenses, check overspending warnings, and track remaining balances.

## 1. Features (功能說明)

- **User Authentication (帳號登入驗證):** Authenticates using `B4205532` / `55555` with a limit of 5 login attempts.
- **Fixed Monthly Spending Setup (固定每月消費額度設定):** Prompts once after login for the planned monthly spending amount and calculates the daily baseline allowance (`Planned Amount / 30 days`).
- **1. Simulated Meal Spending & Reserve Fund (餐費模擬與預備金計算):**
  - Asks for the number of meals per day first, stores each meal cost in a `double[]` array (`Meal 1`, `Meal 2`, ...), and sums the daily total.
  - Computes the 30-day meal total and compares it against the planned spending amount to show a monthly **Surplus** or **Deficit**.
  - Adds any positive surplus directly into the **Reserve Fund (預備金)**.
- **2. Actual Daily Spending Used & Warning Check (每日實際餐費紀錄與超支警告):**
  - Asks for the actual number of meals eaten today first, stores each actual meal cost in a `double[]` array, and computes today's total.
  - Compares today's actual spending against the usable daily allowance, prints a **WARNING** if exceeded, and displays the **Remaining Total Balance** immediately after each entry.
- **3. View Asset & Reserve Summary (資產與餘額總覽):** Displays the account ID, planned spending amount, usable daily allowance, total actual spending so far, remaining balance, and total Reserve Fund.

## 2. Project Structure & Key Concepts (專案架構與程式觀念)

- `AssetAccount.java`: Custom class encapsulating account credentials, fixed monthly allowance, 30-day baseline calculation, actual spending accumulation, and Reserve Fund updates using `private` fields, constructors, getters, and `static` authentication/constants.
- `Main.java`: Controls program flow (`switch` menu, `for` loops and `double[]` arrays for per-meal input, helper methods for input validation, `try-catch` error handling, and formatted output).

## 3. Environment & How to Run (執行環境與方式)

- **Language & JDK:** Java (JDK 14 or higher recommended; tested with OpenJDK 27).
- **Run via IDE (IntelliJ IDEA / Eclipse):**
  1. Place `AssetAccount.java` and `Main.java` in the `src` folder.
  2. Run `Main.java`.
- **Run via Terminal:**
  ```bash
  javac AssetAccount.java Main.java
  java Main
  ```
- **Default Login Credentials:**
  - **Username:** `B4205532`
  - **Password:** `55555`

## 4. Sample Execution / Live Run Output (實際執行範例)

```text
=== PERSONAL ASSET & ALLOWANCE SYSTEM ===
Enter username: B4205532
Enter password: 55555
--- PLANNED SPENDING SETUP ---
Enter amount to spend: 20000
Login successful! Planned monthly spending: 20000.00 | Daily baseline: 666.67

=== MAIN MENU ===
1. Simulated Meal Spending & Surplus/Deficit
2. Actual Daily Spending Used & Warning Check
3. View Asset & Reserve Summary
4. Exit
Choose an option (1-4): 1
--- 1. SIMULATED MEAL SPENDING ---
Enter number of meals per day: 3
Enter cost for Meal 1: 80
Enter cost for Meal 2: 150
Enter cost for Meal 3: 170
If you spend 400.00 per day for 30 days (12000.00 total), surplus is: 8000.00
Added 8000.00 to Reserve Fund. Current Reserve Fund: 8000.00

=== MAIN MENU ===
1. Simulated Meal Spending & Surplus/Deficit
2. Actual Daily Spending Used & Warning Check
3. View Asset & Reserve Summary
4. Exit
Choose an option (1-4): 2
--- 2. ACTUAL DAILY SPENDING USED ---
Enter actual number of meals eaten today: 3
Enter actual cost for Meal 1: 120
Enter actual cost for Meal 2: 300
Enter actual cost for Meal 3: 350
Meals eaten today: 3 | Actual used today: 770.00 | Usable daily allowance: 666.67
WARNING: You exceeded today's usable allowance by 103.33!
Total actual used so far: 770.00 | Remaining total balance: 19230.00

=== MAIN MENU ===
1. Simulated Meal Spending & Surplus/Deficit
2. Actual Daily Spending Used & Warning Check
3. View Asset & Reserve Summary
4. Exit
Choose an option (1-4): 3
--- 3. ASSET & ALLOWANCE SUMMARY ---
Account: B4205532
Planned Spending Amount: 20000.00
Usable Daily Allowance: 666.67
Total Actual Used So Far: 770.00
Remaining Amount: 19230.00
Reserve Fund (from surplus simulation): 8000.00

=== MAIN MENU ===
1. Simulated Meal Spending & Surplus/Deficit
2. Actual Daily Spending Used & Warning Check
3. View Asset & Reserve Summary
4. Exit
Choose an option (1-4): 4
Program exited. Goodbye!
```

## 5. Test Cases (測試案例：一般情境與特殊情境)

| Scenario Type | Input Example | Expected Result |
| :--- | :--- | :--- |
| **Normal Case (Login & Setup)** | `B4205532` / `55555`, planned amount `20000` | Logs in successfully; sets daily baseline to `666.67` and opens Main Menu. |
| **Normal Case (Meal Simulation)** | Option `1`, `3` meals (`80`, `150`, `170`) | Calculates `400.00`/day (`12000.00` for 30 days), shows surplus `8000.00`, and adds to Reserve Fund. |
| **Normal Case (Actual Spending)** | Option `2`, `2` meals (`200`, `250`) | Totals `450.00` (within `666.67` daily limit) and prints remaining total balance (`19550.00`). |
| **Edge Case (Overspending Warning)** | Option `2`, `3` meals (`120`, `300`, `350`) | Totals `770.00` (> `666.67`), prints `WARNING` with excess amount (`103.33`), and updates remaining balance. |
| **Edge Case (Zero Meals / Invalid Input)** | `0` meals or non-numeric text / negative number | Handles `0` meals cleanly (`0.00`) and catches invalid/negative inputs with a retry prompt instead of crashing. |

## 6. References & AI Collaboration Disclosure (參考來源與 AI 協作說明)

- **References (參考來源):** Oracle Java SE Documentation (`java.util.Scanner`, `java.util.InputMismatchException`, `java.lang.IllegalArgumentException`).
- **AI Collaboration Disclosure (AI 協作說明):**
  - **AI Tool Used (使用工具):** Gemini.
  - **Usage Purpose (使用用途):** Assisted in structuring the two-class console design, writing input validation helper methods, and drafting documentation.
  - **Modifications & Verification (自行修改與驗證):** Adapted the input flow to ask for meal count before per-meal costs using arrays in both simulation and actual spending, removed intermediate estimation lines in favor of monthly surplus/deficit calculation, added remaining total balance output after each actual spending entry, removed code comments, and tested both normal and edge cases directly in IntelliJ IDEA.
