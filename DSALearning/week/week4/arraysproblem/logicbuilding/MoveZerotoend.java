package logicbuilding;


import java.util.Arrays;

public class MoveZerotoend {
    public static void main(String[]args){

        int[] arr={2,0,4,0,5,9,0,10};

        int j=0;// position to place next non-zero

        for(int i=0;i<arr.length;i++){
             if(arr[i]!=0){
                int temp=arr[i];
                      arr[i] =arr[j];
                      arr[j]=temp;
                      j++;
 
             }
        }

        System.out.println(Arrays.toString(arr));
     
    }
     
}


//noswap o(n)
// int j = 0;
// for (int i = 0; i < arr.length; i++) {
//     if (arr[i] != 0) {
//         arr[j++] = arr[i];
//     }
// }
// while (j < arr.length) {
//     arr[j++] = 0;
// }