package RecursionAndBacktracking;

public class SumOfNaturalNumbers {

    static int sumOfNums(int n){

        int sum=0;

        if(n==0){
            return 0;
        }
        sum=n+sumOfNums(n-1);

        return sum;

    }

    public static void main(String[] args){

        int result = sumOfNums(5);
        System.out.println(result);

    }

}
