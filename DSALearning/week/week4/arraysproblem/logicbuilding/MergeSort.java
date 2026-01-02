package logicbuilding;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MergeSort {

    //one of the best sorting algorthim o(n log n) other sort are 0(n2)
public static void main(String[] args){
    int [] a={1,3,4,5};
    int [] b={2,4,6};

    int[]result=new int [a.length+b.length];
    int i=0;
    int j=0;
    int k=0;
    // merge and compare 
    while(i<a.length&&j<b.length){
        if(a[i]<b[j]){
               result[k++] =a[i++];
        }
        else {
             result[k++] =b[j++];
        }

    }
    //extra join 
    while(i<a.length){
         result[k++] =a[i++];
    }

     while(j<b.length){
         result[k++] =b[j++];
    }
    
   System.out.println(Arrays.toString(result));




}}
