
import java.util.Scanner;

public class RemoveWhitespaces {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (!Character.isWhitespace(ch)) {
                result = result + ch;
            }
        }

        System.out.println("String without whitespaces: " + result);

        sc.close();
    }
}
