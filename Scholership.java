import java.util.Scanner;
public class Scholership {
    public static void main(String []args){
        double GPA;
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter GPA: ");
        GPA = input.nextDouble() ;
        
        if (GPA == 4.0) {
            System.out.println("A+");
        }
        else if (GPA >= 3.6 && GPA < 4.0) {
            System.out.println("A");
        }
        else if ( GPA >= 3.2 && GPA < 3.6) {
            System.out.println("B");
        }
        else if ( GPA >= 2.8 && GPA < 3.2) {
            System.out.println("C");
        }
        else if ( GPA >= 2.4 && GPA < 2.8) {
            System.out.println("D");
        }
        else if ( GPA >= 2.0 && GPA < 2.4) {
            System.out.println("E");
        }
        else {
            System.out.println("FAIL");
        }
        
        input.close();
        
        }
        
        
        
    }