package cinex.model;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Transaction {
    
    private String transactionId;
    private String userId;
    private String module;
    private double amount;
    private String description;
    private Date timestamp;
    
    private static final SimpleDateFormat DF = new SimpleDateFormat("dd/MM/yyyy hh:mm a");
    
    public Transaction() {
        this.transactionId = "TXN" + System.currentTimeMillis();
        this.timestamp = new Date();
    }
    
    public Transaction(String userId, String module, double amount, String description) {
        this();
        this.userId = userId;
        this.module = module;
        this.amount = amount;
        this.description = description;
    }
    
    public String getTransactionId() { return transactionId; }
    public String getUserId() { return userId; }
    public String getModule() { return module; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public Date getTimestamp() { return timestamp; }
    public String getFormattedDate() { return DF.format(timestamp); }
}