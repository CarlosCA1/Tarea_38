import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Scanner;

public class Tarea_38 {
    public static void main (String[] args) throws NoSuchAlgorithmException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce una contraseña: ");
        String password = scanner.nextLine();

        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(password.getBytes());
        byte [] resumen = md.digest();

        String hex = HexFormat.of().formatHex(resumen);
        System.out.println(hex);

        System.out.println("Usuario registrado. Inicie sesión para probar.");

        Scanner scanner2 = new Scanner(System.in);
        System.out.println("Introduce tu contraseña: ");
        String password2 = scanner2.nextLine();

        MessageDigest md2 = MessageDigest.getInstance("SHA-256");
        md2.update(password2.getBytes());

        byte [] resumen2 = md2.digest();

        String hex2 = HexFormat.of().formatHex(resumen2);
        System.out.println(hex2);

        if (hex.equals(hex2)) {
            System.out.println("ACCESO CONCEDIDO");
        } else {
            System.out.println("Error: Credenciales inválidas");
        }
    }
}
