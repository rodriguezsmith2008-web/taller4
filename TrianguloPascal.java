
import java.util.Scanner;

public class TrianguloPascal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el número de filas: ");
        int filas = scanner.nextInt();

        for (int i = 0; i < filas; i++) {
            int numero = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(numero +" ");

                numero = numero * (i - j) / (j + 1);
            }
            System.out.println();
        }

        scanner.close();
   
    }
}
