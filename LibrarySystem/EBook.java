public class EBook extends Book {
    // Additional attribute
    private double fileSize; // in MB

    // Constructor
    public EBook(String title, String author, int year, double fileSize) {
        super(title, author, year);
        this.fileSize = fileSize;
    }

    // Specific method
    public double downloadTime(double speed) {
        return fileSize / speed; // time in seconds
    }

    // Override displayInfo to include file size and download time
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("File Size: " + fileSize + " MB");
        // We'll call downloadTime with a sample speed; you can pass speed as parameter
        // if needed
        // For the example, we'll show download time at a given speed in main
    }
}