public class Transactions {

    // constructor for transaction
    private final double amount;
    private final String description;
    private final String type;

    // Constructor for transactions class
    Transactions(double amount, String description, String type) {
        this.amount = amount;
        this.description = description;
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    //overriding toString() method
    public String toString() {
        return String.format("%s: - ₹%.2f - %s",type, amount, description);
    }
}
