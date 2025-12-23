//   SECOND VERSION (UPDATED) instead of using tree we are making a tree and then using it...
import java.util.Scanner;
import java.io.*;

class Node {
    int left;
    int data;
    int right;

    public Node(int l, int d, int r) {
        left = l;
        data = d;
        right = r;
    }
}

public class BinarySearchTree2 {
    public static void main(String[] args) {
        int[] arr = {45,52,77,17,49,38,20,60,93,95,25};
        Node[] table = new Node[arr.length];
        for(int i=0;i<table.length;i++){
            table[i] = new Node(-1,arr[i],-1);
        }
        for(int i=1;i<table.length;i++){    // start from 1 bcz 0 is root
            int cur=0;
            while (true) { // Traversing..
                if(table[i].data < table[cur].data){    // Left side
                    if(table[cur].left == -1){
                        table[cur].left = i;
                        break;
                    }else{
                        cur = table[cur].left;
                    }
                }else{                                  // Right side
                    if(table[cur].right == -1){
                        table[cur].right = i;
                        break;
                    }else{
                        cur = table[cur].right;
                    }
                }    
            }
        }

        System.out.println("PROGRAM: BINARY TREE SEARCH\n");
        int q = 0;
        do {
            System.out.println(
                "Ask any question among the following by choosing 1-5 respectively: " +
                "\n1. Print LEAF NODES of the tree." +
                "\n2. Search a number from the tree and mention its index no." +
                "\n3. Display the PARENT and CHILD NODES of that no." +
                "\n4. Show IN-ORDER TRAVERSAL of the tree." +
                "\n5. Use/read data table from text file." +
                "\nEnter the number of question (1-5): "
            );
            Scanner qs = new Scanner(System.in);
            q = qs.nextInt();

            if (q == 1) displayLeafNodes(table);
            else if (q == 2) {
                Scanner inp = new Scanner(System.in);
                System.out.println("\nEnter a number to search it from the tree: ");
                int n = inp.nextInt();
                searchNumber(table, n);
            } 
            else if (q == 3) {
                Scanner inp = new Scanner(System.in);
                System.out.println("\nEnter a number to search it from the tree: ");
                int n = inp.nextInt();
                displayParentChildNodes(table, n);
            } 
            else if (q == 4) {
                System.out.println("In-Order Traversal of above tree is: ");
                inOrderTraversal(table, 0);
            }
            else if (q == 5) {
                inputFromTextFile();
            }
        } while (q != 1 && q != 2 && q != 3 && q != 4 && q != 5);
    }

    public static void displayLeafNodes(Node[] table) {
        int countLeaf = 0;
        System.out.println("Following are the leaf nodes of this tree:");
        for (int i = 0; i < table.length; i++) {
            if (table[i].left == -1 && table[i].right == -1) {
                System.out.print(table[i].data + "\t");
                countLeaf++;
            }
        }
        System.out.println("\nTotal no. of leaf nodes: " + countLeaf);
    }

    public static void searchNumber(Node[] table, int n) {
        boolean found = false;
        for (int i = 0; i < table.length; i++) {
            if (table[i].data == n) {
                System.out.println("Number is found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("No number found!");
    }

    public static void displayParentChildNodes(Node[] table, int n) {
        boolean found = false;
        for (int i = 0; i < table.length; i++) {
            if (table[i].data == n) {
                found = true;
                int left = table[i].left;
                int right = table[i].right;

                if (left == -1 && right == -1) 
                    System.out.println("No Child node found!");
                else if (right == -1)  
                    System.out.println("Child node of " + n + " is " + table[left].data);
                else if (left == -1)  
                    System.out.println("Child node of " + n + " is " + table[right].data);
                else 
                    System.out.println("Child nodes of " + n + " are " + table[left].data + ", " + table[right].data);

                if (i != 0) {
                    boolean parentFound = false;
                    for (int j = 0; j < table.length; j++) {
                        if (table[j].left == i || table[j].right == i) {
                            System.out.println("Parent node of " + n + " is " + table[j].data);
                            parentFound = true;
                        }
                    }
                    if (!parentFound)
                        System.out.println("Parent not found in given table data!");
                } else 
                    System.out.println(n + " is root node means it has no parent node");
                break;
            }
        }
        if (!found) System.out.println("No Parent or Child found!");
    }

    public static void inOrderTraversal(Node[] table, int i) {
        if (i == -1) return;
        inOrderTraversal(table, table[i].left);
        System.out.print(table[i].data + "\t");
        inOrderTraversal(table, table[i].right);
    }

    public static void inputFromTextFile() {
        Node[] table = new Node[11];
        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Admin\\Documents\\BST_data.TAB"))) {
            String line;
            int r = 0;
            br.readLine();   // Skip 1st line
            while ((line = br.readLine()) != null && r < 11) {
                String[] parts = line.trim().split("\\s+");
                if (parts.length == 3) {
                    int l = Integer.parseInt(parts[0]);
                    int d = Integer.parseInt(parts[1]);
                    int ri = Integer.parseInt(parts[2]);
                    table[r] = new Node(l, d, ri);
                    r++;
                }
            }
            System.out.println("Following data is read from the file:");
            for (int i = 0; i < table.length; i++) {
                if (table[i] != null)
                    System.out.println(table[i].left + "\t" + table[i].data + "\t" + table[i].right);
            }
        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}
