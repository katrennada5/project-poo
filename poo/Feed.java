public class Feed {
    private String name;
    private int quantity;

    public Feed(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public void display() {
        System.out.println("Feed: " + name + " | Quantity: " + quantity);
    }
}