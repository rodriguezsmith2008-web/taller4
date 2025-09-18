
import java.util.Scanner;

public class Binario {
    public static void main(String[] args) {
        
        Scanner scanner=new Scanner(System.in);
        System.err.println("ingrese el numero");
        int num =scanner.nextInt();
  

        while (num!=0) {

            
            int residuo=num%2;
            System.err.print(residuo);
            num=num/2;

            
        }
        scanner.close();
 

    }
}
