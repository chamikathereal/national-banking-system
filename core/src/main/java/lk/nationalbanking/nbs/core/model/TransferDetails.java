package lk.nationalbanking.nbs.core.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class TransferDetails implements Serializable {
    private String fromAccount;
    private String toAccount;
    private BigDecimal amount;
    private String description;
    private String schedulerUsername;
    private String transactionType;

    public TransferDetails() {}

    public TransferDetails(String fromAccount, String toAccount, BigDecimal amount, String description, String schedulerUsername, String transactionType) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.description = description;
        this.schedulerUsername = schedulerUsername;
        this.transactionType = transactionType;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSchedulerUsername() {
        return schedulerUsername;
    }

    public void setSchedulerUsername(String schedulerUsername) {
        this.schedulerUsername = schedulerUsername;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
}
