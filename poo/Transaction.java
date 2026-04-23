public class Transaction {
    private String type;
    private int amount;

    public Transaction(String type, int amount) {
        this.type = type;
        this.amount = amount;
    }

    public void display() {
        System.out.println("Type: " + type + " | Amount: " + amount);
    }
}
