package logicbuilding;

import java.util.Arrays;

public class Sorted012 {
    public static void main(String[] args){

        //Dutch National flag algorithm 
    int [] a={0,2,1,2,0};

    

    int low=0;
    int mid=0;
    int high=a.length-1;

    while(mid<=high){
        if(a[mid]==0){
            swap(a,low,mid);
            low++;
            mid++;
        }
        else if(a[mid]==1){
            mid++;
        }
        else {
             swap(a,mid,high);
              high--;

        }
        

    }

     System.out.println(Arrays.toString(a));
      
}


     static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    
   

    }

}
