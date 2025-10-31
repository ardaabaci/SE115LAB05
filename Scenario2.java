import java.util.Scanner;
public class Scenario2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter base and exp number: ");
        long a = sc.nextLong();
        int b = sc.nextInt();
        System.out.println(power(a,b));

    }

    public static long power(long base, int exp){
        if (exp <0){
            return -1;
        }
        if(exp==0){
            return 1;}

            return base * power(base, exp-1);
    }
}