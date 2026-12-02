import java.util.Scanner;
public class Main {
    //calculator method 
    static void calculate(int num1, int num2, String op){
      switch(op){
        case "add":
        System.out.println("Addition : " + (num1+num2));
        break;
        case "sub":
        System.out.println("Subtraction : " + (num1-num2));
        break;
        case "mul":
        System.out.println("Multiplication : " + (num1*num2));
        break;
        case "div":
        System.out.println("Division : " + (num1/num2));
        break;
        default:
        System.out.println("Invalid Operations!");
        break;
      }
    }
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      System.out.print("Enter the Choise (add/sub/mul/div) : ");
        String op = input.nextLine();
        System.out.print("Enter Num1 : ");
        int num1 = input.nextInt();
        System.out.print("Enter Num2 : ");
        int num2 = input.nextInt();
        


      calculate(num1,num2,op);
      
    }
}