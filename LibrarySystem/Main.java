public class Main {
    public static void main(String[] args) {
        // Create 2 PrintedBook objects
        PrintedBook book1 = new PrintedBook("Java Programming", "James Smith", 2022, 250);
        PrintedBook book2 = new PrintedBook("Data Structures", "Robert Lafore", 2018, 400);

        // Create 2 EBook objects
        EBook ebook1 = new EBook("AI Basics", "Sarah Lee", 2023, 40.0);
        EBook ebook2 = new EBook("Python Crash Course", "Eric Matthes", 2020, 15.5);

        // Display info and specific methods
        System.out.println("=== Printed Books ===");
        book1.displayInfo();
        System.out.println(); // blank line
        book2.displayInfo();
        System.out.println();

        System.out.println("=== E-Books ===");
        // For ebooks, we call displayInfo then also show download time at a given speed
        ebook1.displayInfo();
        double speed = 10.0; // MB/s
        System.out.println("Download Time at " + speed + " MB/s: " + ebook1.downloadTime(speed) + " seconds");
        System.out.println();

        ebook2.displayInfo();
        System.out.println("Download Time at " + speed + " MB/s: " + ebook2.downloadTime(speed) + " seconds");
    }
}