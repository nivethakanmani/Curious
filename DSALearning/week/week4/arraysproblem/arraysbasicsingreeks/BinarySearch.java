package arraysbasicsingreeks;

public class BinarySearch {

    public static void main(String []args){
        int[] arr = {1, 8, 9, 10, 11, 12, 14, 15, 16, 20, 21, 30, 37, 38, 41};
        int target = 20;

        int low=0;
        int high=arr.length-1;

        while(low<=high){
            int mid=(low+high)/2;

            if(arr[mid]==target){
                System.out.println("Target found at index: " + mid);
                return;
            }else if (arr[mid]<target) {
                low=mid+1;
                
            }
            else{
                high=mid-1;
            }
        }
        System.out.println("Target not found");

    }
}
