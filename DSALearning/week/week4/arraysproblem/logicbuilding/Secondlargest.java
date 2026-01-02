package logicbuilding;

public class Secondlargest {
   public static void main(String[]args){
    int[] arr={10,10,5};
    int largest=arr[0];
    int Secondlargest=-1;

    for(int i=0;i<arr.length;i++){
        if(arr[i]>largest){
            Secondlargest=largest;
            largest=arr[i];      
        }else if(arr[i]>Secondlargest && arr[i]!=largest){
            Secondlargest=arr[i];
        }
        
        
        

    }
    System.out.println(Secondlargest);
    
   }    

}
