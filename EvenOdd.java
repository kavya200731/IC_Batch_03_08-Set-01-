import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        //Even Or Odd
        int a = 10;
        int b = 20;
        int c = 56;

        String res = (a%2==0) ? "Even" : "Odd"  ;

        System.out.println(res);

        // largest of three numbers

        if (a >= b && a >= c) {
            System.out.println("Largest number: " + a);
        }
        else if (b >= a && b >= c) {
            System.out.println("Largest number: " + b);
        }
        else {
            System.out.println("Largest number: " + c);
        }

        // multiplicatio table
        for(int i = 1; i <= a; i++){
            System.out.println(a+"*"+i+"="+(a*i));
        }
        

        //SUm of digits
        System.out.print("Enter a number: ");
        int num = Math.abs(sc.nextInt());

        int sum = 0;

        while (num > 0) {

            int digit = num % 10;

            sum = sum + digit;

            num = num / 10;
        }

        System.out.println("Sum of digits: " + sum);

        //palindrome 
        System.out.print("Enter a number: ");
        int num1 = sc.nextInt();

        int original = num1;
        int reverse = 0;

        while (num1 > 0) {

            int digit = num1 % 10;

            reverse = reverse * 10 + digit;

            num1 = num1 / 10;
        }

        if (original >= 0 && original == reverse) {
            System.out.println("Palindrome Number");
        }
        else {
            System.out.println("Not a Palindrome Number");
        }

    }
}
