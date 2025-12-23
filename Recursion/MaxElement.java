// QUESTION 3 : Max of an array

public class MaxElement { 
    static int mx = 0;

    public static int maxV(int[] arr, int i) {
        if (i == arr.length)
            return mx;
        if (mx < arr[i])
            mx = arr[i];
        return maxV(arr, i + 1);
    }

    public static void main(String[] args) {
        int[] arr = { 5, 42, 33, 9, 10 }; // unsorted array
        int res = maxV(arr, 0);
        System.out.println("Max value in unsorted array is: " + res);
    }
}