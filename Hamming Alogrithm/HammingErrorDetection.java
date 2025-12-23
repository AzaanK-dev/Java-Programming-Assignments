import java.util.Scanner;
public class HammingErrorDetection {
    public static void main(String[] args) {
        System.out.println("Enter received bits:");
        Scanner read = new Scanner(System.in);
        String inp = read.nextLine();
        int[] msg = new int[inp.length()];
        for (int i = 0; i < inp.length(); i++) {
            msg[i] = (inp.charAt(i) == '0') ? 0 : 1;
        }
        detectAndCorrect(msg);
        read.close();
    }
    public static void detectAndCorrect(int[] msg) {
        int n = msg.length;
        int r = 0;
        while (Math.pow(2, r) <= n) r++;
        int errorPos = 0;
        for (int i = 0; i < r; i++) {
            int parityPos = (int) Math.pow(2, i);
            int sum = 0;
            for (int j = 1; j <= n; j++) {
                if (((j >> i) & 1) == 1) {
                    sum += msg[j - 1];
                }
            }
            if (sum % 2 != 0) {
                errorPos += parityPos;
            }
        }
        if (errorPos == 0) {
            System.out.println("No error detected.");
            System.out.print("Message is correct: ");
        } else {
            System.out.println("Error detected at bit position: " + errorPos);
            msg[errorPos - 1] = (msg[errorPos - 1] == 0) ? 1 : 0;
            System.out.print("Corrected message: ");
        }
        for (int bit : msg) {
            System.out.print(bit);
        }
        System.out.println();
    }
}