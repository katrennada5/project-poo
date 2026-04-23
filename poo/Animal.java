public class Animal {
    private int id;
    private String type;
    private int age;

    public Animal(int id, String type, int age) {
        this.id = id;
        this.type = type;
        this.age = age;
    }

    public void display() {
        System.out.println("ID: " + id + " | Type: " + type + " | Age: " + age);
    }
}

