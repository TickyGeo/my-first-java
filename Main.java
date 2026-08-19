import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      System.out.println("Hey, type something: ");
      String input = scanner.nextLine();
      System.out.println("You typed: " + input);
      scanner.close();
    }
}
