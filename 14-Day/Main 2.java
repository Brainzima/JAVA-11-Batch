import java.util.Scanner;
public class Main {
    // bodmas method
    static void bodmas(){
        Scanner input = new Scanner(System.in);
        System.out.println("You - Choose BODMAS Calculation :");
                System.out.print("Enter the Choise (add/sub/mul/div) : ");
                String op = input.next();
                System.out.print("Enter Num1 : ");
                int num1 = input.nextInt();
                System.out.print("Enter Num2 : ");
                int num2 = input.nextInt();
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
    static void minmax(){
        Scanner input = new Scanner(System.in);
        System.out.println("You - Choose MIN & MAX Out Of n Numbers :");
                System.out.print("How many numbers you want to check : ");
                int n = input.nextInt();
                System.out.print("Enter Number 1: ");
                int firstNum = input.nextInt();
                int min = firstNum;
                int max = firstNum;

                for (int i = 1; i < n; i++) {
                    System.out.print("Enter Number " + (i + 1) + ": ");
                    int current = input.nextInt();
                    if (current < min) {
                        min = current;
                    }
                    if (current > max) {
                        max = current;
                    }
                }
                System.out.println("Minimum Number: " + min);
                System.out.println("Maximum Number: " + max);
    }
    static void sumen(){
        Scanner input = new Scanner(System.in);
        System.out.println("You - Choose Sum Of All Even Numbers Out Of n Numbers :");
                System.out.print("How many even numbers you want to sum : ");
                int count = input.nextInt();
                int evenSum = 0;
                for (int i = 0; i < count; i++) {
                    System.out.print("Enter Number " + (i + 1) + ": ");
                    int val = input.nextInt();
                    if (val % 2 == 0) {
                        evenSum += val;
                    }
                }
                System.out.println("Sum of all even numbers: " + evenSum);
    }
    static void apcircle(){
        Scanner input = new Scanner(System.in);
        System.out.println("You - Choose Area & perimeter Of Circle :");
                System.out.print("Enter radius of Circle : ");
                int r = input.nextInt();
                System.out.println("Area of Circle = " + (3.14*r*r));
                System.out.println("Perimeter of Circle = " + (2*3.14*r));
    }
    static void leapcheck(){
        Scanner input = new Scanner(System.in);
        System.out.println("You - choose Leap Year Check :");
                System.out.print("Enter Year : ");
                int year = input.nextInt();
                if (year % 4==0){
                    System.out.println(year + " is a Leap Year.");
                }else{
                    System.out.println(year + " is not a Leap Year.");
                }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("******************** Choose Option ********************");
        System.out.println("1. BODMAS Calculation");
        System.out.println("2. MIN & MAX Out Of n Numbers");
        System.out.println("3. Sum Of All Even Numbers Out Of n Numbers");
        System.out.println("4. Area & perimeter Of Circle");
        System.out.println("5. Leap Year Check");
        System.out.print("Enter Choice Number : ");
        int num = input.nextInt();

        switch(num){
            case 1:
                bodmas();
                break;
            case 2:
                minmax();
                break;
            case 3:
                sumen();
                break;
            case 4:
                apcircle();
                break;
            case 5:
                leapcheck();
                break;
            default:
                System.out.println("Wrong Option");
        }
    }
}