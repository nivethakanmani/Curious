package DSALearning.week.week3.problem;

public class OptimizePrimeTillN {

     public static void main(String[] args) {
        int n = 5;

        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;

            for (int j = 2; j * j <= i; j++) {   // √i optimization
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(i);
            }
        }
    }

}
