package main;

import java.util.ArrayList;

import account.Account;
import exceptions.accountAlreadyExists.AccountAlreadyExists;
import exceptions.invalidAccountsCreation.InvalidAccountsCreation;
import exceptions.noSuchAccount.NoSuchAccount;
import financeManager.FinanceManager;
import income.Income;
import outcome.Outcome;

public class Main {
    public static void main(String[] args) {
        FinanceManager fm = new FinanceManager("Thiago");

        Account acc1 = new Account("Gastos Fijos", 50.0);
        Account acc2 = new Account("Libertad Financiera", 10.0);
        Account acc3 = new Account("Largo Plazo", 10.0);
        Account acc4 = new Account("Educación", 10.0);
        Account acc5 = new Account("Ocio", 10.0);
        Account acc6 = new Account("Caridad", 10.0);
        ArrayList<Account> accounts = new ArrayList<>();
        accounts.add(acc1);
        accounts.add(acc2);
        accounts.add(acc3);
        accounts.add(acc4);
        accounts.add(acc5);
        accounts.add(acc6);

        try {
            fm.addAccounts(accounts);
        } catch (InvalidAccountsCreation | AccountAlreadyExists e) {
            System.out.println(e.getMessage());
        }

        Income inc1 = new Income("Tattoo Juan", 50_000.0, "Tatuajes");
        fm.earn(inc1);
        fm.earn(new Income("270/320 Renders Leo", 50_000.00, "Renders"));

        fm.showAccounts();
        Outcome out1 = new Outcome("Aguas", 36000.0, "Alimentación");
        
        try {
            fm.spend("Gastos fijoss", out1);
        } catch (NoSuchAccount e) {
            System.out.println(e.getMessage());
        }
        fm.showAccounts();
        fm.showIncomes();
    }
}
