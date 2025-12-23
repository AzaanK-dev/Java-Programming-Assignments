
public class SelectionSort {

    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        selectionSort(arr);
    }
    public static void selectionSort(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1 ; j<arr.length ; j++){
                if(arr[i] > arr[j]){
                    arr[i] = arr[i] + arr[j];
                    arr[j] = arr[i] - arr[j];
                    arr[i] = arr[i] - arr[j];
                }
            }
        }
        for(int i:arr){
            System.out.print(i+", ");
        }
    }
}
