public class Main {
    public static void main(String[] args) {
        BookInfo b1 = new BookInfo("Atomic Habits","James Clear","Avery, an imprint of Penguin Random House",250,50.0f);
        b1.displayBookDetails();
        EbookInfo e1 = new EbookInfo("C:\\Users\\Admin\\Documents\\data.txt\\","Atomic Habits","James Clear","Avery, an imprint of Penguin Random House",120,1450.99f);     
        e1.displayBookDetails();
        // e1.displayInConsole();
        // e1.displayInNotepad();
        // e1.displayInPDF();
    }
}