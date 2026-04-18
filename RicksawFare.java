import java.util.Scanner;

public class RicksawFare {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println(" Rickshaw Fare Calculator");

        System.out.print("Enter your distance travelled (km):");
        double distance = sc.nextDouble();

        System.out.print("Enter your travelled  time (minutes):");
        double minute = sc.nextDouble();

        System.out.print("Are you a local Customer ? (true/false):");
        boolean Local = sc.nextBoolean();

        System.out.print("Are you travelling at night travel? (true/false):");
        boolean Night = sc.nextBoolean();
        
         double Fare = 100;
        double perKm = 50;
        double perMinute = 20;
        
        
        double subtotal = Fare + (distance * perKm) + (minute * perMinute);

      
        double localdiscount = (Local && distance > 20) ? subtotal - 100 : 0;

        
        double night = Night ? (subtotal * 0.40) : 0;
        
        double grandtotal = subtotal + night - localdiscount;
        
        

        System.out.println("\n Fare Details");
        System.out.println("Total Fare Price:" + grandtotal);
        System.out.println(" Thank you for using my Rickshaw ");
        System.out.println(" Visit Again");

        sc.close();
    }
}