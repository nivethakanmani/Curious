package DSALearning.week.week3.problem;

public class primeNumbertill5 {
    public static void main(String []args){
        int n=11;
        for(int i=2;i<=n;i++){  //giveing number 

            boolean isprime=true;

            for(int j=2;j<i;j++){
                if(i%j==0){
                    isprime=false;
                    break;
                }
            }
        
        if(isprime==true){
            System.out.println(i);
        }

    }

}}
