import java.util.Scanner;
public class Main {
  //declaration of method with parameter
    static void greet(String name){
      System.out.println("Good Morning, " + name);
    }
    //sum method 
    static void sum(int num1, int num2){
      System.out.println("Sum of both number : " + (num1+num2));
    }
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
        System.out.print("Enter Num1 : ");
        int num1 = input.nextInt();
        System.out.print("Enter Num2 : ");
        int num2 = input.nextInt();

      // sum(56,68);

      sum(num1,num2);
      
    }
}