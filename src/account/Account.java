package account;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import exceptions.accountOutOfFundsException.AccountOutOfFundsException;
import financeManager.FinanceManager;
import income.Income;
import outcome.Outcome;

public class Account {
    private String name;
    private double percentage;
    private double amount;
    private List<Outcome> outcomes;
    private FinanceManager financeManager;

    public Account(String name, double percentage, FinanceManager financeManager) {
        this.name = name;
        this.percentage = percentage;
        this.financeManager = financeManager;
        outcomes = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getPercentage() {
        return percentage;
    }

    public double getAmount() {
        return amount;
    }

    public void earn(Income income) {
        this.amount += income.getAmount() * percentage / 100;
    }

    public void spend(Outcome outcome) {
        validateFunds(outcome);
        outcomes.add(outcome);
        amount -= outcome.getAmount();
    }

    public boolean is(String accountName) {
        return name.toLowerCase().equalsIgnoreCase(accountName);
    }

    public ArrayList<Outcome> getAllOutcomes() {
        return new ArrayList<>(outcomes);
    }

    public Outcome getOutcomeById(int id) {
        Iterator<Outcome> it = outcomes.iterator();
        Outcome target = null;

        while (it.hasNext() && target == null) {
            Outcome current = it.next();
            if(current.is(id)) {
                target = current;
            }
        }

        return target;
    }

    public boolean canAfford(Outcome outcome) {
        return amount >= outcome.getAmount();
    }

    private void validateFunds(Outcome outcome) {
        if(!canAfford(outcome)) throw new AccountOutOfFundsException("The Account can not afford the outcome's amount.");
    }

    @Override
    public String toString() {
        return String.format("""
        Account
        \tNombre: %s
        \tPorcentaje: %.2f
        \tSaldo: %.2f
        \tCantidad de Gastos: %d
        """, name, percentage, amount, outcomes.size());
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(obj == null || !(obj instanceof Account account)) return false;

        return account.name.equalsIgnoreCase(name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}
