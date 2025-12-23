import java.util.ArrayList;
import java.util.Scanner;

public class Node {
    int data;
    int ind;
    public Node(int d,int i){
        data = d;
        ind = i;
    }
    
    public static void main(String[] args){
        System.out.println(".:----------| L_I_N_K_E_D  L_I_S_T |------------:.");
        int q=0;
        ArrayList<Integer> values = new ArrayList<>();
        inpValues(values);
        do{
            Node[] linkList = new Node[values.size()];
            int min=10000,si=0;
            for(int i=0;i<values.size();i++){
                linkList[i] = new Node(values.get(i),-1);
            }
            for(int i=0;i<values.size();i++){
                if(min>values.get(i)){
                    min=values.get(i);
                    si=i;
                }
            }

            boolean[] visited = new boolean[values.size()];
            visited[si] = true;
            for(int i=0;i<values.size();i++){
                int ni=-1,secMin=2147483647;
                for(int j=0;j<values.size();j++){
                    if(!visited[j] && secMin>values.get(j)){
                        secMin=values.get(j);
                        ni=j; 
                    }
                }
                if (ni == -1) break;
                linkList[si].ind=ni;
                si=ni;
                visited[ni]=true;
            }
            System.out.println("\nSorted Data:");
            displayNodes(linkList);


            System.out.println(
            "\n1. ADD (add more values in this data):"+
            "\n2. CREATE (create new data)."+
            "\n3. DELETE (delete values from data)"+
            "\n4. END PROGRAM (to end the program)"+
            "\nEnter the number of question(1-4): "
            );
            Scanner qs = new Scanner(System.in);
            q = qs.nextInt();
            qs.nextLine();
            if(q==1){
                System.out.println("Add more values?(y/n)");
                char c=qs.nextLine().charAt(0);
                if(c=='y') inpValues(values);
                else System.out.println("Request denied!");
            }else if(q==2){
                System.out.println("Create new data?(y/n)");
                char c=qs.nextLine().charAt(0);
                if(c=='y'){
                    values.clear();
                    inpValues(values);
                }else System.out.println("Request denied!");
            }else if(q==3){
                System.out.println("Enter the index no. of value you want to delete");
                int di=qs.nextInt();
                if(di<values.size()) values.remove(di);
                else System.out.println("Index not found!");
            }
        }while (q!=4);


    }

    public static void displayNodes(Node linkList[]){
        for(int i=0;i<linkList.length;i++){
            System.out.println(linkList[i].data +", "+ linkList[i].ind);
        }
    }
    
    public static void inpValues(ArrayList<Integer> values){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter VALUES one by one (TYPE 'quit' to finish):");
        while (true) {
            String inp = sc.nextLine();
            if(inp.equalsIgnoreCase("quit")) break;
            values.add(Integer.parseInt(inp));
        }
    }
}