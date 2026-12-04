import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter N Number : ");
        int n = input.nextInt();
        System.out.print("Enter Number 1 : ");
        int first = input.nextInt();
        int min=first,max=first;
        int i=2;
        do{
            System.out.print("Enter Number " + i + " : ");
            int current = input.nextInt();
            if (current < min) {
                min = current;
            }
            if (current > max) {
                max = current;
            }
            i++;
        }while(i <= n);

        System.out.println("Minimum Number: " + min);
        System.out.println("Maximum Number: " + max);

        
    }
}