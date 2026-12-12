package RecursionAndBacktracking;

public class Power {

    static int power(int num, int n){

        if(n==0){
            return 1;
        }

        num=num*power(num,n-1);

        return num;

    }

    public static void main(String[] args){

        int result = power(7,2);
        System.out.println(result);

    }

}
