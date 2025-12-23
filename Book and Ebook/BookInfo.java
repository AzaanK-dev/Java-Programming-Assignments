import java.util.Scanner;
import java.io.File;
import java.awt.Desktop;

public class BookInfo {
    public String bookTitle;
    public String author;
    public String publisher;
    public int numberOfPages;
    public float price;
    private static int numberOfBooks;

    // constructor overloading   
    public BookInfo(String title,String author,String publisher,int noOfPgs){     
        this(title,author,publisher,noOfPgs,0f);  
    }

    public BookInfo(String title,String author,String publisher,int noOfPgs,float price){   
        numberOfBooks++;
        this.bookTitle = title;
        this.author = author;
        this.publisher = publisher;
        this.numberOfPages = noOfPgs;
        this.price = price;
    }
    public int getNoOfBooksObj(){    
        return numberOfBooks;
    }
    public void displayBookDetails(){
        System.out.println("Book Title: " + bookTitle);
        System.out.println("Author: " + author);
        System.out.println("Publisher: "+ publisher);
        System.out.println("Number Of Pages: "+ numberOfPages);
        System.out.println("Price: "+ price);
        System.out.println("---------------------------------------------");
    }   
}

class EbookInfo extends BookInfo{
    String path;
    public EbookInfo(String path,String title,String author,String publisher,int noOfPgs,float price){
        super(title,author,publisher,noOfPgs,price);
        this.path = path; 
    }

    public void displayInConsole(){
        try{
            File book = new File(path);
            Scanner read = new Scanner(book);
            System.out.println("\n" + bookTitle + "  (Written by: "+ author + ")"+ "\n");
            while (read.hasNextLine()) {
                String line = read.nextLine();
                System.out.println(line);
            }
            read.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void displayInNotepad(){
        try{
            File book = new File(path);
            Desktop.getDesktop().open(book);
            System.out.println("File opened in notepad!");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void displayInPDF () {  
        try {
            System.out.println("start chrome \""+path+".pdf\"");
            Runtime.getRuntime().exec(new String[]{
                "cmd", "/c", "start", "chrome", "\""+path+"\""
            });
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}