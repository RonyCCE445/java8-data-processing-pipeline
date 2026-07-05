import java.time.LocalDate;

final public class Transaction {
        private final String transactionId;
        private final String customerName;
        private final double amount;
        private final String category;
        private final LocalDate transactionDate;

    public Transaction(String transactionId, String customerName, double amount, String category, LocalDate transactionDate) {
        this.transactionId = transactionId;
        this.customerName = customerName;
        this.amount = amount;
        this.category = category;
        this.transactionDate = transactionDate;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    @Override
    public String toString() {

        return "Transaction{ "+
                "Id: "+transactionId+
                "\n Customer: "+customerName+
                "\n Amount: "+amount +
                "\n Category: "+category+
                "\n Date: "+transactionDate+
                " } ";


    }

}
