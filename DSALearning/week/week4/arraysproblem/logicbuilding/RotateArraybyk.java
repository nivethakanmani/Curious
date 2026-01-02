package logicbuilding;

public class RotateArraybyk {
     int [] b;
    public static void main(String[] args){
    int [] arr={1,2,3,4,5,6,7,8,9};
    int k=3;
    int j=0;
    int n=arr.length;
    int [] b = null;
    for(int i=n-k;i<n;i++){
         b[j]=arr[i];
      j++;
    }


}}
