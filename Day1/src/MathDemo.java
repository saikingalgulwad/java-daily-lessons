import java.util.Scanner;
public class MathDemo {
    public static void main(String []args){
       Scanner sc = new Scanner(System.in);
       System.out.print("enter your first number :");
       int first = sc.nextInt();
       System.out.print("enter your second number :");
       int second = sc.nextInt();
       System.out.print("Enter your option :");
       char option = sc.next().charAt(0);
       switch (option){
           case '+':System.out.println(first+" + "+second+" = "+(first+second));
           break;
           case '-':System.out.println(first+" - "+second+" = "+(first-second));
           break;
           case '*':System.out.println(first+" * "+second+" = "+(first*second));
           break;
           case '/':System.out.println(first+" / "+second+" = "+(first/second));
           break;
           case '%':System.out.println(first+" % "+second+" = "+(first%second));
           break;
           default:System.out.println("invalid option");
       }
    }
}
