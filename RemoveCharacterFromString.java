
import java.util.Scanner;

public class RemoveCharacterFromString {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.print("Enter character to remove: ");
        char remove = sc.next().charAt(0);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch != remove) {
                result.append(ch);
            }
        }

        System.out.println("String after removing character: " + result);

        sc.close();
    }
}
