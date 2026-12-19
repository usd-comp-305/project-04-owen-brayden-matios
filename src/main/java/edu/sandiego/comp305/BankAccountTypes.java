package edu.sandiego.comp305;

public enum BankAccountTypes {
    CHECKING("CheckingAccount"),
    SAVINGS("SavingsAccount");

    private final String typeName;

    BankAccountTypes(final String typeName) {
        this.typeName = typeName;
    }

    public String getBankType() {
        return typeName;
    }
}
