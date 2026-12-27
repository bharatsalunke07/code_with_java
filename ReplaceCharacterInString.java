
import java.util.Scanner;

public class ReplaceCharacterInString {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.print("Enter character to replace: ");
        char oldChar = sc.next().charAt(0);

        System.out.print("Enter new character: ");
        char newChar = sc.next().charAt(0);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == oldChar) {
                result.append(newChar);
            } else {
                result.append(ch);
            }
        }

        System.out.println("String after replacement: " + result);

        sc.close();
    }
}
