
import java.util.Scanner;

public class ContadorD {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.err.println("Ingrese el digito  que quieres revisar");
        int digito = scanner.nextInt();
        System.err.println("Ingrese el numero ");
        int num =scanner.nextInt();
        int aparece=0;

       while (num!=0) {

        int digito2;
        digito2=num%10;
        if (digito==digito2) {
            aparece++;
        }
        num=num/10;
        
       }

       System.err.println("El digito aparece "+aparece+" veces");
        scanner.close();
    

    }
}
