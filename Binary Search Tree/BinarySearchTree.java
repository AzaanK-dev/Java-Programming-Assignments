// Basic Version USING binary search tree and working..
import java.util.Scanner;
import java.io.*;
public class BinarySearchTree {
    public static void main(String[] args){
        int[][] table = {
            {3,45,1},
            {4,52,2},
            {7,77,8},
            {-1,17,5},
            {-1,49,-1},
            {6,38,-1},
            {-1,20,10},
            {-1,60,-1},
            {-1,93,9},
            {-1,95,-1},
            {-1,25,-1}
        };
        System.out.println("PROGRAM: BINARY TREE SEARCH\n");
        int q=0;
        do {
            System.out.println(
            "Ask any question among the following by choosing 1-4 respectively: "+
            "\n1. Print LEAF NODES of the tree."+
            "\n2. Search a number from the tree and mention its index no."+
            "\n3. Display the PARENT and CHILD NODES of that no."+
            "\n4. Show IN-ORDER TRAVERSAL of the tree."+
            "\n5. Use/read data table from text file."+
            "\nEnter the number of question(1-4): "
            );
            Scanner qs = new Scanner(System.in);
            q = qs.nextInt();

            if(q==1) displayLeafNodes(table);
            else if(q==2){
                Scanner inp = new Scanner(System.in);
                System.out.println("\nEnter a number to search it from the tree: ");
                int n=inp.nextInt();
                searchNumber(table,n);
            } 
            else if(q==3){
                Scanner inp = new Scanner(System.in);
                System.out.println("\nEnter a number to search it from the tree: ");
                int n=inp.nextInt();
                displayParentChildNodes(table,n);
            } 
            else if(q==4) {
                System.out.println("In-Order Traversal of above tree is: ");
                inOrderTraversal(table,0);
            }
            else if(q==5) {
                inputFromTextFile();
            }
        } while (q!=1 && q!=2 && q!=3 && q!=4 && q!=5);
    }


    public static void displayLeafNodes(int[][] table){
        int countLeaf=0,r=11,c=3;
        System.out.println("Following are the leaf nodes of this tree:");
        for(int i=0;i<r;i++){
            if(table[i][0]==-1 && table[i][2]==-1){
                System.out.print(table[i][1]+"\t");
                countLeaf++;
            }
        }
        System.out.println("\nTotal no. of leaf nodes: "+countLeaf);
    }  

    public static void searchNumber(int[][] table,int n){
        boolean found=false;
        for(int i=0;i<11;i++){
            if(table[i][1]==n){
                System.out.println("Number is found at index "+i);
                found=true;
                break;
            }
        }    
        if(!found) System.out.println("No number found!");
    }

    public static void displayParentChildNodes(int[][] table,int n){
        int c1=0,c2=0;
        boolean notFound=true;
        for(int i=0;i<11;i++){
            if(table[i][1]==n){
                c1=table[i][0];
                c2=table[i][2];
                if(c1==-1 && c2==-1) System.out.println("No Child node found!");
                else if(c2==-1)  System.out.println("Child node of "+n+" is "+table[c1][1]);
                else if(c1==-1)  System.out.println("Child node of "+n+" is "+table[c2][1]);
                else System.out.println("Child nodes of "+n+" are "+table[c1][1]+", "+table[c2][1]);

                if(i!=0){
                    for(int j=0;j<11;j++){
                        if(table[j][0]==i || table[j][2]==i)  System.out.println("Parent node of "+n+" is "+table[j][1]);
                    }
                }else System.out.println(n+" is root node means it has no parent node");
                break;
            }else notFound=false;
        }
        if(!notFound) System.out.println("No Parent or Child found!");    
    }

    public static void inOrderTraversal(int[][] table,int i){
        if(i==-1) return;
        inOrderTraversal(table, table[i][0]);
        System.out.print(table[i][1] + "\t");
        inOrderTraversal(table, table[i][2]);
    }

    public static void inputFromTextFile(){
        int[][] table = new int[11][3];
        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Admin\\Documents\\BST_data.TAB"))) {
            String line;
            int r = 0;
            br.readLine();   // Skip 1st line
            while ((line = br.readLine()) != null && r < 11) {
                String[] parts = line.trim().split("\\s+");
                if (parts.length == 3) {
                    table[r][0] = Integer.parseInt(parts[0]); // Left
                    table[r][1] = Integer.parseInt(parts[1]); // Data
                    table[r][2] = Integer.parseInt(parts[2]); // Right
                    r++;
                }
            }
            System.out.println("Following data is read from the file:");
            for (int i = 0; i < table.length; i++) {
                System.out.println(table[i][0] + "\t" + table[i][1] + "\t" + table[i][2]);
            }
        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}




