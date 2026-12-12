package RecursionAndBacktracking;

public class Factorial {

    static int factorial(int n){

        if(n==0){
            return 1;
        }

        int fact = n*factorial(n-1);

        return fact;

    }

    public static void main(String[] args){

        int result = factorial(5);
        System.out.println(result);

    }

}
