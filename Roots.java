// to determine the roots of a quadratic equation 
import java.util.*;
public class Roots{
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a:");
        float a=sc.nextFloat();
        System.out.println("Enter b:");
        float b=sc.nextFloat();
        System.out.println("Enter c:");
        float c=sc.nextFloat();
        float d=(b*b)-4*a*c;
//        there are three cases ..... Case 1 - if d=0 then root a = root b= (-b)/2a
//        Case 2- if d>0 then root a=(-b + sq root d )/2a and root b=(-b-sq root d )/2a
//        Case 3- if d<0 then real=-b/2a and imaginary = sq root (-d)/2a
        if(d==0){
            System.out.println("root1 , root2 = " + (-b)/2*a);

        }else if(d>0){
            System.out.println("root1 = " + (-b + Math.sqrt(d))/2*a);
            System.out.println("root2 = " + (-b - Math.sqrt(d))/2*a);
        }else{
            System.out.println("real" + (-b)/2*a);
            System.out.println("imaginary" + Math.sqrt(-d)/2*a);
        }

    }
}