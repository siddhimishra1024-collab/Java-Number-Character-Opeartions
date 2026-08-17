import java.util.*;
public class Quotient_Remainder{
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of Dividend:");
        int dividend=sc.nextInt();
        System.out.println("Enter value of Divisor:");
        int divisor=sc.nextInt();
        int rem=dividend % divisor;
        System.out.println("Remainder = " + rem);
        int quo=dividend/divisor;
        System.out.println("Quotient = " + quo);
    }
}