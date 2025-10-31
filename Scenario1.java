import java.util.Scanner;
public class Scenario1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer: ");
        int a = sc.nextInt();
        System.out.println(sumDigits(a));
    }

    public static int sumDigits(int n){
        if (n<0){
            return -1;
        }
        if(n<10){
            return n;}
        return  (n % 10) + sumDigits(n / 10);
    }
}