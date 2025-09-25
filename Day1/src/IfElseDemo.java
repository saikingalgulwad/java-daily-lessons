import  java.util.Scanner;
public class IfElseDemo {
    public  static  void main(String []args){

        //even or odd number checking program

     Scanner sc = new Scanner(System.in);
     System.out.print("Enter a number :");
     int num = sc.nextInt();
     if(num%2==0){
         System.out.println("Even number :"+num);
     }else{
         System.out.println("Odd number :"+num);
     }
     // without using %
        if((num/2)*2==num){
            System.out.println("Even number :"+num);
        }else{
            System.out.println("Odd number :"+num);
        }
    }
}
