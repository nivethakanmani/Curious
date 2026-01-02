package arraysbasicsingreeks;
// Given an array arr[] of size n, containing elements from the range 1 to n, and each element 
// appears at most twice, return an array of all the integers that appears twice.
import java.util.*;
public class ArrayDuplicates {
    public static void main(String[]args){

        //Brute force
      int[] arr={3, 1, 2, 3, 2};
      ArrayList<Integer> a=new ArrayList<>();
      int n=arr.length;
    //     for(int i=0;i<n;i++){
    //         for(int j=i+1;j<n;j++){
    //             if(arr[i]==arr[j]){
    //                 a.add(arr[i]);
    //             }
    //         }

    //     }
    //     System.out.println(a);
    // }

    //optimized solution frequency array when it works means if the array values with range of that work otherwise no because 31 index 56 index this approach is invalid 

    // int[] freq=new int[n+1];
    // for(int i=0;i<n;i++){
    //     freq[arr[i]]++;  
    //  }
    //i=0  arr[0]=3 fre[3]=1 [000100],i=1 fre[1]=1 [010100],i=2 fre[2]=1 [011100] ,i=3 fre[3]=2 [011200],i=4 fre[2] [012200]
    
    // suppose the array is increase as 33 or 360r59 big values means  not in array range value 

    HashMap<Integer,Integer> hash=new HashMap<>();
    for(int num:arr){
        hash.put(num,hash.getOrDefault(num,0)+1);
    }

    for(int key:hash.keySet()){
        if(hash.get(key)>1){
            a.add(key);
        }

    }

    System.out.println(a);

    
}
}
