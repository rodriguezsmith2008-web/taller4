
import java.util.Random;

public class Contraseña {

    public static void main(String[] args) {

        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "0123456789"
                + "!@#$%&*";
        Random random = new Random();
        String contrasena = "";

        for (int i = 0; i < 12; i++) {
            int indice = random.nextInt(caracteres.length());
            contrasena = contrasena + caracteres.charAt(indice);
        }

        System.out.println("Contraseña aleatoria: " + contrasena);
    }
}
