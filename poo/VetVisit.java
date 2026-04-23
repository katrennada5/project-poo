public class VetVisit {
    private String date;
    private String note;

    public VetVisit(String date, String note) {
        this.date = date;
        this.note = note;
    }

    public void display() {
        System.out.println("Date: " + date + " | Note: " + note);
    }
}
