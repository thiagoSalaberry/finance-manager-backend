package financeManager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import account.Account;
import exceptions.accountAlreadyExists.AccountAlreadyExists;
import exceptions.invalidAccountsCreation.InvalidAccountsCreation;
import exceptions.noSuchAccount.NoSuchAccount;
import income.Income;
import outcome.Outcome;
import transfer.Transfer;

public class FinanceManager {
    private static final double ACCOUNTS_PERCENTAGE_SUM = 100.0;
    private String owner; 
    private List<Account> accounts;
    private List<Income> incomes;
    private List<Transfer> transfers;

    public FinanceManager(String owner) {
        this.owner = owner;
        accounts = new ArrayList<>();
        incomes = new ArrayList<>();
        transfers = new ArrayList<>();
    }

    public String getOwner() {
        return owner;
    }

    public void addAccounts(List<Account> accounts) throws InvalidAccountsCreation, AccountAlreadyExists {
        validateAccountsCreation(accounts);
        this.accounts = accounts;
    }

    public void addIncome(Income income) {
        incomes.add(income);
    }

    public void addTransfer(Transfer transfer) {
        transfers.add(transfer);
    }

    public void earn(Income income) {
        incomes.add(income);
        for (Account account : accounts) {
            account.earn(income);
        }
    }

    public void spend(String accountName, Outcome outcome) throws NoSuchAccount {
        Account target = getAccountByName(accountName);
        if(target == null) throw new NoSuchAccount("The Account with name '" + accountName + "' does not exist.");

        target.spend(outcome);
    }

    public boolean hasAccount(Account account) {
        return accounts.contains(account);
    }

    public ArrayList<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }

    public ArrayList<Income> getAllIncomes() {
        return new ArrayList<>(incomes);
    }

    public ArrayList<Transfer> getAllTransfers() {
        return new ArrayList<>(transfers);
    }

    public Account getAccountByName(String accountName) {
        Iterator<Account> it = accounts.iterator();
        Account target = null;

        while (it.hasNext() && target == null) {
            Account current = it.next();
            if(current.is(accountName)) {
                target = current;
            }
        }

        return target;
    }
    
    public Income getIncomeById(int id) {
        Iterator<Income> it = incomes.iterator();
        Income target = null;
    
        while (it.hasNext() && target == null) {
            Income current = it.next();
            if(current.is(id)) {
                target = current;
            }
        }
    
        return target;
    }

    public void showAccounts() {
        for (Account account : accounts) {
            System.out.println(account);
        }
    }

    public void showIncomes() {
        for (Income income : incomes) {
            System.out.println(income);
        }
    }

    private void validateAccountsCreation(List<Account> accounts) throws InvalidAccountsCreation, AccountAlreadyExists {
        Set<Account> accountsSet = new HashSet<>(accounts);
        if(accounts.size() != accountsSet.size()) throw new AccountAlreadyExists();

        double total = 0;
        for (Account account : accounts) {
            total += account.getPercentage();
            if(total > ACCOUNTS_PERCENTAGE_SUM) throw new InvalidAccountsCreation("The sum of the percentages of the accounts exceeds 100%: " + total);
        }
        if(total < ACCOUNTS_PERCENTAGE_SUM) throw new InvalidAccountsCreation("The sum of the percentages of the accounts does not reach 100%: " + total);
    }
}
