import java.security.MessageDigest;
import java.util.Scanner;

public class HashingSHA256 {

    public static String generateHash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes());

            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();

        } catch (Exception e) {
            return "Error hashing";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Plain Text: ");
        String text = input.nextLine();

        String hashResult = generateHash(text);
        System.out.println("Hasil Hash SHA-256: " + hashResult);
    }
}
