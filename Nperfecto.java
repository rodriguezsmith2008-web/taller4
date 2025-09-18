import java.util.Scanner;;

public class Nperfecto {

    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);
        System.out.println("Ingres un numero que creas que es un numero  perfecto");

        int Num = Scanner.nextInt();
        int Suma = 0;
        for (int i = 1; i < Num; i++) {
            if (Num % i == 0) {
                Suma += i;

            }

        }
        if (Suma == Num) {

            System.out.println("Es un numero perfecto");

        } else {
            System.out.println("No es un numero perfecto");
        }

        Scanner.close();
  
    }

}
