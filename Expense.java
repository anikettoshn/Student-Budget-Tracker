import java.time.LocalDate;

public class Expense implements Comparable<Expense> {
    private LocalDate date;
    private String description;
    private String category;
    private double amount;

    public Expense(LocalDate date, String description, String category, double amount) {
        this.date = date;
        this.description = description;
        this.category = category;
        this.amount = amount;
    }

    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }

    // Replace commas with spaces so user-entered descriptions do not split into extra CSV columns
    public String toCSV() {
        String cleanDesc = description.replace(",", " ");
        return date + "," + cleanDesc + "," + category + "," + amount;
    }

    // Compare other to this so Collections.sort orders expenses from highest to lowest amount
    @Override
    public int compareTo(Expense other) {
        return Double.compare(other.amount, this.amount);
    }
}
