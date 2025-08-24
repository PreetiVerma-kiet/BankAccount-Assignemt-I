# BankAccount Assignment

## Problem
Implement a class `BankAccount` with:
- Private fields: `accountNumber`, `balance`
- `public static String bankName = "XYZ Bank";`
- `public static final double MIN_BALANCE = 500.0;`
- Methods:
  - `deposit(double amount)`
  - `withdraw(double amount)`
  - `displayAccountDetails()`

## Instructions (for Students)
1. Open Eclipse → New Java Project → Name it `BankAccountAssignment`.
2. Copy `BankAccount.java` into the `src` folder.
3. Complete all TODOs.
4. You can test your code by running `BankAccountTest.java` (already provided).
   - Right-click → Run As → JUnit Test
5. Commit & push changes to GitHub.
6. Your code will be auto-tested on GitHub:
   - Check the **Actions** tab or commit status (green/red check).

## Grading
- ✅ Deposit works
- ✅ Withdraw works (respects MIN_BALANCE)
- ✅ Invalid withdraw doesn’t change balance
- ✅ Static `bankName` shared by all accounts
