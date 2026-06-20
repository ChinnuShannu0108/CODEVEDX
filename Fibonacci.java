import java.util.Scanner;

public class Fibonacci {

    //to generate fibonacci series
    static void generateFibonacci(int n) {
        int f = 1, s = 1, t;
        System.out.println(f);
        System.out.println(s);

        for (int i = 3; i <= n; i++) {
            t = f + s;
            System.out.println(t);
            f = s;
            s = t;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input validation
        System.out.print("Enter number of terms: ");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid! Enter a valid number.");
            sc.next();
            System.out.print("Enter number of terms: ");
        }

        int n = sc.nextInt();

        // it checks positive number 
        if (n <= 0) {
            System.out.println("Please enter a positive number.");
        } else {
            generateFibonacci(n);
        }

       
    }
}
