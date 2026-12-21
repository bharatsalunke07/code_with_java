
import java.util.Scanner;

public class CheckOnlyDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean onlyDigits = !str.isEmpty();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!Character.isDigit(ch)) {

                onlyDigits = false;
                break;
            }
        }

        if (onlyDigits) {
            System.out.println("String contains only digits.");
        } else {
            System.out.println("String does not contain only digits.");
        }

        sc.close();
    }
}
