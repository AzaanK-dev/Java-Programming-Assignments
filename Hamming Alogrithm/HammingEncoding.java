import java.util.*;
public class HammingEncoding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter data bits: ");
        String inp = sc.nextLine();
        int[] data = convertStringToBit(inp);

        int noOfParityBits = 0;   // finding no of bits
        while ( Math.pow(2, noOfParityBits) < (data.length + noOfParityBits + 1)) noOfParityBits++;

        int[] msg = addParityBits(data,noOfParityBits);     // msg after this is using 1-based index 
        parityBitCalculation(msg,noOfParityBits);
    }
    public static int[] convertStringToBit(String inp) {
        int[] arr = new int[inp.length()];
        for (int i = 0; i < inp.length(); i++) {
            if (inp.charAt(i) == '1')
                arr[i] = 1;
            else
                arr[i] = 0;
        }
        return arr;
    }

    public static int[] addParityBits(int[] data,int noOfParityBits) {
        int parityPos =  1;
        int[] arr = new int[data.length + noOfParityBits + 1];
        
        for (int i = 1,j = 0; i < arr.length ; i++) {  
            if (i == parityPos) {
                arr[i] = 0;
                parityPos *= 2;
            } else {
                arr[i] = data[j];
                j++;
            }
        }
        return arr;
    }

    public static int[] parityBitPos(int noOfParityBits) {
        int[] parityBitPos = new int[noOfParityBits];
        for(int i=0;i<noOfParityBits;i++){
            parityBitPos[i] = (int)Math.pow(2,i);
        }
        return parityBitPos;
    }

    public static void parityBitCalculation(int[] arr, int noOfParityBits) {
        int[] parityPos = parityBitPos(noOfParityBits);

        for (int i = 0; i < noOfParityBits; i++) {
            int gap = (int)Math.pow(2,i);  // parityPos[i] same as this 
            int count = 0;
            for (int j = 1; j < arr.length; j++) {
                // Check if this bit position is covered by the current parity bit
                if (((j / gap) % 2 == 1) && j != gap) {
                    if (arr[j] == 1) {
                        count++;
                    }
                }
            }
            if(count%2==0) arr[parityPos[i]] = 0;
            else  arr[parityPos[i]] = 1;
        }
        for(int i=1;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
}
