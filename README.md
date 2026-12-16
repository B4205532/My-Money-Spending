# My-Money-Spending (個人消費與零用金管理系統)

A Java console application designed to help students manage a fixed monthly living allowance, simulate daily meal budgets, record actual daily meal expenses, check overspending warnings, and track remaining balances.

## 1. Features (功能說明)

- **User Authentication (帳號登入驗證):** Authenticates using `B4205532` / `55555` with a limit of 5 login attempts.
- **Fixed Monthly Spending Setup (固定每月消費額度設定):** Prompts once after login for the planned monthly spending amount and calculates the daily baseline allowance (`Planned Amount / 30 days`).
- **1. Simulated Meal Spending & Reserve Fund (餐費模擬與預備金計算):**
  - Asks for the number of meals per day first, then prompts for the cost of each individual meal (`Meal 1`, `Meal 2`, ...).
  - Computes the 30-day meal total and compares it against the planned spending amount to show a monthly **Surplus** or **Deficit**.
  - Adds any positive surplus directly into the **Reserve Fund (預備金)**.
- **2. Actual Daily Spending Used & Warning Check (每日實際餐費紀錄與超支警告):**
  - Asks for the actual number of meals eaten today first, then prompts for the actual cost of each meal.
  - Compares today's actual spending against the usable daily allowance, prints a **WARNING** if exceeded, and displays the **Remaining Total Balance** after each entry.
- **3. View Asset & Reserve Summary (資產與餘額總覽):** Displays the account ID, planned spending amount, usable daily allowance, total actual spending so far, remaining balance, and total Reserve Fund.

## 2. Project Structure & Key Concepts (專案架構與程式觀念)

- `AssetAccount.java`: Custom class encapsulating account credentials, fixed monthly allowance, 30-day baseline calculation, actual spending accumulation, and Reserve Fund updates using `private` fields, constructors, getters, and `static` authentication/constants.
- `Main.java`: Controls program flow (`switch` menu, `for` loops for per-meal input, helper methods for input validation, `try-catch` error handling, and formatted output).

## 3. Environment & How to Run (執行環境與方式)

- **Language & JDK:** Java (JDK 14 or higher recommended; tested with OpenJDK 27).
- **Run via IDE (IntelliJ IDEA / Eclipse):**
  1. Place `AssetAccount.java` and `Main.java` in the `src` folder.
  2. Run `Main.java`.
- **Run via Terminal:**
  ```bash
  javac AssetAccount.java Main.java
  java Main
