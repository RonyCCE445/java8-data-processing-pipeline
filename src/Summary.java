public class Summary {
    private final int transactionCount;
    private final double totalRevenue;

    public Summary(int transactionCount, double totalRevenue){
        this.transactionCount = transactionCount;
        this.totalRevenue = totalRevenue;
    }

    public int getTransactionCount(){
        return transactionCount;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    @Override
    public String toString(){
        return "Summary{ TransactionCount = "+transactionCount+ ", TotalRevenue = "+totalRevenue +" } ";
    }
}
