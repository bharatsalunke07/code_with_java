
import java.util.Scanner;
import java.util.HashSet;

public class FirstRepeatedCharacter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        HashSet<Character> seen = new HashSet<>();

        boolean found = false;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (seen.contains(ch)) {

                System.out.println("First repeated character: " + ch);

                found = true;
                break;

            } else {

                seen.add(ch);
            }
        }

        if (!found) {
            System.out.println("No repeated character found.");
        }

        sc.close();
    }
}
