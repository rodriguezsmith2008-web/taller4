
import java.util.Scanner;

public class AnaisisTexto {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String frase = scanner.nextLine();
        int espacios = 0;
        int letras = 0;
        int palabras =1;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == ' ' ) {
                espacios++;
                palabras++;

            }else{
                letras++;
            }

        }

        System.err.println("El texto tiene "+palabras+" palabras tambien tiene "+espacios+" espacios y tiene "+letras+" letras");


        scanner.close();
    }

}
