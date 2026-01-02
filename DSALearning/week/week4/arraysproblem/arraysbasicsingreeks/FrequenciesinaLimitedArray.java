package arraysbasicsingreeks;

import java.util.HashMap;
import java.util.List;

public class FrequenciesinaLimitedArray {

    public static void main(String[] args){
        int [] arr={3, 3, 3, 3}; // [0, 2, 2, 0, 1]  
        int n=arr.length;  
        
        HashMap<Integer,Integer> a=new HashMap<>();
        
        int[] frequency=new int[n+1];
        for (int i = 0; i < n; i++) {
               frequency[arr[i]]++;
}
       for (int i = 1; i <= n; i++) {
    System.out.print(frequency[i] + " ");
}

    
        
    }

}
