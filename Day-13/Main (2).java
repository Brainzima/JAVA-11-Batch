import java.util.Scanner;
public class Main {
  //declaration of method with parameter
    static void greet(String name){
      System.out.println("Good Morning, " + name);
    }
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
        System.out.print("Your Name : ");
        String in = input.nextLine();

      //calling method with argument
      greet(in);
    }
}