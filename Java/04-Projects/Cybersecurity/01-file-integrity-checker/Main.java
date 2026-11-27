import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Main {
    static String sha256(Path path) throws IOException, NoSuchAlgorithmException {
        // TODO: Read file bytes.
        // TODO: Create a SHA-256 MessageDigest and calculate the digest.
        // TODO: Return the digest as a lowercase hexadecimal string.
        return "";
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java Main <practice-file>");
            return;
        }

        try {
            System.out.println("SHA-256: " + sha256(Path.of(args[0])));
        } catch (IOException | NoSuchAlgorithmException ex) {
            System.err.println("Could not calculate file hash: " + ex.getMessage());
        }
    }
}
