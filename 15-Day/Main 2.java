import java.util.Scanner;
public class Main {

    static Double kgToGram(Double kg){
        return kg * 1000;
    }

    static Double usdToInr(Double usd){
        return usd * 92.81;
    }

    static Double inrToUsd(Double inr){
        return inr / 92.81;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // kg test
        // System.out.print("Enter KG : ");
        // Double kg = input.nextDouble();

        // Double gram = kgToGram(kg);

        // System.out.println(gram + "g");

        //usdToInr
        System.out.print("Enter USD : ");
        Double usd = input.nextDouble();

        Double inr = usdToInr(usd);

        System.out.println("$"+usd + " = Rs." + inr);

        //inrToUsd
        // System.out.print("Enter INR : ");
        // Double inr = input.nextDouble();

        // Double usd = inrToUsd(inr);

        // System.out.println("Rs."+ inr + " = $" + usd);
       
    }
}