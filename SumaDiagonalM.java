
import java.util.Scanner;

public class SumaDiagonalM {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        System.err.println("Ingese nueve numeros");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                matriz[i][j] = scanner.nextInt();

            }

        }

        for (int i = 0; i < matriz.length; i++) {
            System.err.println();
            for (int j = 0; j < matriz.length; j++) {

                System.out.print(matriz[i][j]);

            }

        }
        System.err.println();

        int suma = 0;

        for (int i = 0; i < matriz.length; i++) {
            suma +=matriz[i][i];
            
        }
        System.err.println("\n la suma es "+suma);

        scanner.close();
        scanner.close();
    }
}
