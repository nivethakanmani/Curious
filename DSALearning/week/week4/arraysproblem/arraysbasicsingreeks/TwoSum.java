package arraysbasicsingreeks;

import java.util.HashSet;

public class TwoSum {
    public static void main(String []args){
        int [] arr={1, -2, 1, 0, 5};
        int target= 0;
        boolean a=false;
    //     for(int i=0;i<arr.length;i++){
    //         for(int j=0;j<arr.length;j++){
    //             if(arr[i]+arr[j]==target){
    //                  a=true;
    //                  break;
    //             }

    //         }
    
    //     }
    //     System.out.println(a);

    // }

    //optimize solution 
    HashSet<Integer> num=new HashSet<>();
    for(int hash:arr){
     int needed=target-hash;
     if(num.contains(needed)){
          a=true;
     }
        num.add(hash);
    }
     System.out.println(a);


    }
}
