
import java.util.Scanner;

public class capicua {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.err.println("Ingresa el numero");
        int numero =scanner.nextInt();
        int original=numero;
        int alrevez=0;


        while (numero!=0) {

            int digito=numero%10;
            alrevez=(alrevez*10)+digito;
            numero=numero/10;
            
        }

        if (original==alrevez) {
            System.err.println("Es capicua");
            
        }else{
            System.err.println("No es capicua");
        }

        scanner.close();

    }
}
