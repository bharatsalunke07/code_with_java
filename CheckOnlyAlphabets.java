
import java.util.Scanner;

public class CheckOnlyAlphabets {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean onlyAlphabets = !str.isEmpty();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!Character.isLetter(ch)) {

                onlyAlphabets = false;
                break;
            }
        }

        if (onlyAlphabets) {
            System.out.println("String contains only alphabets.");
        } else {
            System.out.println("String does not contain only alphabets.");
        }

        sc.close();
    }
}
