import java.util.*;
public class Armstr {

    static boolean isArmstrong(int number){
        int a = number;
        int digits = String.valueOf(number).length();
        int sum = 0;

        while (number > 0){
            int r = number %10;
            sum += Math.pow(r, digits);
            number = number/10;
        }
        return sum == a;
    }
    public static void main(String[] args)
    
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        while(!sc.hasNextInt()){
            System.out.println("Invalid input please enter integer");
            sc.next();
            System.out.print("Enter a number");
        }
        int n = sc.nextInt();
        if(isArmstrong(n)){
            System.out.println(n+" is an Armstrong number");
        }
        else{
            System.out.println(n+" is Not Arm Strong number");
        }
             
        
        
        }
        
        
          
}
