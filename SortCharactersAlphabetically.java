
import java.util.Arrays;
import java.util.Scanner;

public class SortCharactersAlphabetically {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Convert string into character array
        char[] characters = str.toCharArray();

        // Sort characters in ascending order
        Arrays.sort(characters);

        // Convert sorted character array into string
        String result = new String(characters);

        System.out.println("String after sorting: " + result);

        sc.close();
    }
}
