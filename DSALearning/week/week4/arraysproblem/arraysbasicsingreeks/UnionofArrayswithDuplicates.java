package arraysbasicsingreeks;

import java.util.HashSet;

public class UnionofArrayswithDuplicates {

    public static void main(String[] args){

    int [] a={1, 2, 3};
    int [] b={4, 5, 6};

    HashSet<Integer> hash=new HashSet<>();
    for(int num :a){
        hash.add(num);
    }
    for(int num1:b ){
        hash.add(num1);
    }

    System.out.println(hash);

    }

}
