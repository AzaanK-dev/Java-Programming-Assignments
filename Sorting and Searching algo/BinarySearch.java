import java.util.Arrays;

public class BinarySearch{
    public static void main(String[] args){
        int[] arr = {32,43,5,33,1,42,5,32,23,235,4,25};
        int tar = 25; 
        Arrays.sort(arr);  // sorting must
        int ind = BinSearch(arr,tar);
        if(ind==-1) System.out.println("No index found");
        else System.out.println("At index: "+ind);
    }
    public static int BinSearch(int[] arr,int tar){
        int l=0;
        int r=arr.length-1;
        while (l<=r) {
            int mid = l+(r-l)/2;
            if(arr[mid]==tar) return mid;
            else if(arr[mid]<tar) l = mid+1;
            else r = mid-1;
        }
        return -1;
    }
    
}