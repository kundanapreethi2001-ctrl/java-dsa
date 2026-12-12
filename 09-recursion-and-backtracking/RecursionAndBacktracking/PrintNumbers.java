package RecursionAndBacktracking;

public class PrintNumbers {

    static void printNumsAscending(int n){

        if(n==0){
            return;
        }

        printNumsAscending(n-1);
        System.out.println(n);

    }

    static void printNumsDescending(int n){

        if(n==0){
            return;
        }

        System.out.println(n);
        printNumsDescending(n-1);

    }

    public static void main(String[] args){

        printNumsAscending(5);
        System.out.println("---------");
        printNumsDescending(5);

    }

}
