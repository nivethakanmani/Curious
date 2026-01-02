package DSALearning.week.week3.problem;

public class reverse {
    public static void main(String[]args){
        int n=325345;
        int reverse=0;
        while(n>0){
            int ld=n%10;
            reverse=reverse*10+ld;
            n=n/10;
        }
        System.out.println("Reversed number:"+reverse);

}}
