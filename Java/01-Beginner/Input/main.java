import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            // user asks for their name
            System.out.println("Enter your name: ");
            
            String name = scanner.nextLine();
            // Program prints out users name  
            System.out.println("Hello " + name + " Welcome to Java coding");
        }
    }
    
}
