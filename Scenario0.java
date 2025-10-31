import java.util.Scanner;
public class Scenario0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer for factorial: ");
        int a = sc.nextInt();
        System.out.println(factorial(a));
    }

    public static int factorial(int n){
        if(n==0){
            return 1;
        }
        return n * factorial(n - 1);
    }

}