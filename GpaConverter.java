import java.util.Scanner;
public class GpaConverter {
    public static void main(String [] args) {
        double GPA;
         Scanner sc = new Scanner(System.in);
        GPA = sc.nextDouble();
         if (GPA ==4.0) {
             System.out.println("A+");
             
         }
         else if (GPA >= 3.6 && GPA<= 4.0 ) {
             System.out.println("A");
            }
            else if (GPA >= 3.2 && GPA <= 4.0) {
                System.out.println("B+");
                
            }
              else if (GPA >= 2.8 && GPA <= 4.0) {
                System.out.println("B");
         }
         else if (GPA >= 2.4 && GPA <= 4.0) {
                System.out.println("C+");
    }
     else if (GPA >= 2.0 && GPA <= 4.0) {
                System.out.println("C");
            }
            else 
            System.out.println("Fail");
        }
}