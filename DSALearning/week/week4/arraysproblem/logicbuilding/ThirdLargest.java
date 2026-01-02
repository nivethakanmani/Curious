package logicbuilding;

public class ThirdLargest {
   public static void main(String[]args){
    int[] arr={10, 20, 20, 5, 30};
        int largest=arr[0];
    int Secondlargest=Integer.MIN_VALUE;
    int thirdLargest=Integer.MIN_VALUE;

    for(int i=0;i<arr.length;i++){
        if(arr[i]>largest){
            thirdLargest=Secondlargest;
            Secondlargest=largest;
            largest=arr[i];      
        }else if(arr[i]>Secondlargest && arr[i]!=largest){
            thirdLargest=Secondlargest;
            Secondlargest=arr[i];
        }else if(arr[i]<Secondlargest&& arr[i]>thirdLargest){
             thirdLargest=arr[i];
        }
        
        
        

    }
    System.out.println(thirdLargest);
    
   }    


}
