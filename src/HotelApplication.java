import java.util.Scanner;

public class HotelApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            MainMenu.start(scanner);
        } finally {
            scanner.close();
        }
    }
}
