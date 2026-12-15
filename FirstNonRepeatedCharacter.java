
import java.util.Scanner;
import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatedCharacter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        LinkedHashMap<Character, Integer> frequency =
                new LinkedHashMap<>();

        // Count the frequency of each character
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }

        // Find the first non-repeated character
        boolean found = false;

        for (Map.Entry<Character, Integer> entry :
                frequency.entrySet()) {

            if (entry.getValue() == 1) {

                System.out.println(
                    "First non-repeated character: " + entry.getKey()
                );

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeated character found.");
        }

        sc.close();
    }
}
