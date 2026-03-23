public class PrintedBook extends Book {
    // Additional attribute
    private int pages;

    // Constructor
    public PrintedBook(String title, String author, int year, int pages) {
        super(title, author, year); // call parent constructor
        this.pages = pages;
    }

    // Specific method
    public int readingTime() {
        return pages * 2; // 1 page = 2 minutes
    }

    // Override displayInfo to include pages and reading time
    @Override
    public void displayInfo() {
        super.displayInfo(); // call parent's displayInfo
        System.out.println("Pages: " + pages);
        System.out.println("Reading Time: " + readingTime() + " minutes");
    }
}