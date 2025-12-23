import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.io.File;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class StructuredFileManipulating {
    public static void main(String[] args) throws Exception {
        File file = new File("C:\\Users\\Admin\\Documents\\FileManipulatingCodeData.txt");
        totalAmount(file);               //QUESTION 1
        employIdWiseSum(file);           //QUESTION 2
        productWiseSum(file);            //QUESTION 3
        regionWiseSum(file);             //QUESTION 4
        monthWiseSum(file);              //QUESTION 5
        daysWiseSum(file);               //QUESTION 6
        menuAutoControls(file);          //CHALLENGE QUESTION 
    }

    public static void menuAutoControls(File file)throws Exception{
        Scanner read = new Scanner(file);
        if (read.hasNextLine()) {
            String[] header = read.nextLine().split("\t");
            
            System.out.println("||---------MENU----------||");
            for (int i = 0; i < (header.length-2); i++) {           // Display 1st stage
                System.out.println((i + 1) + ". " + header[i]);
            }
            System.out.print("Choose any option (1-" + (header.length-2) + "): ");
            Scanner sc = new Scanner(System.in);
            int inp1 = sc.nextInt();
            if(inp1<1 || inp1>header.length) System.out.println("Invalid Option Chosen!");
            else{
                HashSet<String> items = new HashSet<>();     // for storing unique values
                while (read.hasNextLine()) {
                    String[] line = read.nextLine().split("\t");
                    String item = line[inp1 - 1];
                    items.add(item);
                }
                String[] itemsArr = items.toArray(new String[0]);
                int j = 0;
                for (; j < itemsArr.length; j++) {                // Display 2nd stage
                    System.out.println((j + 1) + ". " + itemsArr[j]);
                }
                System.out.print("Choose any option (1-" + j + "): ");
                int inp2 = sc.nextInt();
                if(inp2<1 || inp2>itemsArr.length) System.out.println("Invalid Option Chosen!");
                else{
                    Scanner read2 = new Scanner(file);
                    if (read2.hasNextLine())    read2.nextLine();
                    int amount=0;
                    while (read2.hasNextLine()) {               // Find the required item sum...
                        String[] line = read2.nextLine().split("\t");
                        String item = line[inp1 - 1];
                        if(item.equalsIgnoreCase(itemsArr[inp2 - 1])) amount += Integer.parseInt(line[4]) * Integer.parseInt(line[5]);
                    }
                    System.out.println("Total Amount for "+ itemsArr[inp2 - 1] +": "+amount);
                    read2.close();
                }
            }
            sc.close();
        }
        read.close();
    }

    public static void totalAmount(File myFile) throws Exception {
        Scanner read = new Scanner(myFile);
        int sum = 0;
        if (read.hasNextLine())
            read.nextLine();
        while (read.hasNextLine()) {
            String[] line = read.nextLine().split("\t");
            sum += (Integer.parseInt(line[4]) * Integer.parseInt(line[5]));
        }
        System.out.println("Total Amount Of Sales: " + sum);
        read.close();
    }

    public static void employIdWiseSum(File myFile) throws Exception {
        Scanner read = new Scanner(myFile);
        HashMap<String, Integer> eIdSums = new HashMap<>();
        if (read.hasNextLine())
            read.nextLine();
        while (read.hasNextLine()) {
            String[] line = read.nextLine().split("\t");
            String eId = line[2];
            int amount = Integer.parseInt(line[4]) * Integer.parseInt(line[5]);
            eIdSums.put(eId, eIdSums.getOrDefault(eId, 0) + amount);
        }
        eIdSums.forEach((eId, sum) -> System.out.printf("%-10s| %d%n", eId, sum));
        read.close();
    }

    public static void regionWiseSum(File myFile) throws Exception {
        Scanner read = new Scanner(myFile);
        HashMap<String, Integer> regionSums = new HashMap<>();
        if (read.hasNextLine())
            read.nextLine();
        while (read.hasNextLine()) {
            String[] line = read.nextLine().split("\t");
            String region = line[1];
            int amount = Integer.parseInt(line[4]) * Integer.parseInt(line[5]);
            regionSums.put(region, regionSums.getOrDefault(region, 0) + amount);
        }
        regionSums.forEach((region, sum) -> System.out.printf("%-10s| %d%n", region, sum));
        read.close();
    }

    public static void productWiseSum(File myFile) throws Exception {
        Scanner read = new Scanner(myFile);
        HashMap<String, Integer> productSums = new HashMap<>();
        if (read.hasNextLine())
            read.nextLine();
        while (read.hasNextLine()) {
            String[] line = read.nextLine().split("\t");
            String product = line[3];
            int amount = Integer.parseInt(line[4]) * Integer.parseInt(line[5]);
            productSums.put(product, productSums.getOrDefault(product, 0) + amount);
        }
        productSums.forEach((product, sum) -> System.out.printf("%-10s| %d%n", product, sum));
        read.close();
    }

    public static void monthWiseSum(File myFile) throws Exception {
        Scanner read = new Scanner(myFile);
        HashMap<String, Integer> monthSums = new HashMap<>();
        if (read.hasNextLine())
            read.nextLine();
        while (read.hasNextLine()) {
            String[] line = read.nextLine().split("\t");
            String[] date = line[0].split("-");
            String month = date[1];
            int amount = Integer.parseInt(line[4]) * Integer.parseInt(line[5]);
            monthSums.put(month, monthSums.getOrDefault(month, 0) + amount);
        }
        monthSums.forEach((month, sum) -> System.out.printf("%-10s| %d%n", month, sum));
        read.close();
    }

    public static void daysWiseSum(File myFile) throws Exception {
        Scanner read = new Scanner(myFile);
        HashMap<String, Integer> daysSums = new HashMap<>();
        if (read.hasNextLine())
            read.nextLine();
        while (read.hasNextLine()) {
            String[] line = read.nextLine().split("\t");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-MMM-yyyy");
            LocalDate date = LocalDate.parse(line[0], formatter);
            DayOfWeek days = date.getDayOfWeek();
            String day = days.toString().toLowerCase();
            int amount = Integer.parseInt(line[4]) * Integer.parseInt(line[5]);
            daysSums.put(day, daysSums.getOrDefault(day, 0) + amount);
        }
        daysSums.forEach((day, sum) -> System.out.printf("%-10s| %d%n", day, sum));
        read.close();
    }
}