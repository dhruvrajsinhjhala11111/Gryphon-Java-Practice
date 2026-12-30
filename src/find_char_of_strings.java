import java.util.Scanner;
import java.util.LinkedHashSet;
import java.util.Set;

public class find_char_of_strings
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String first = sc.nextLine();
        System.out.print("Enter the second string: ");
        String second = sc.nextLine();

        Set<String> secondWords = new LinkedHashSet<>();
        for (String word : second.split("[^\\p{L}\\p{N}_]+"))
        {
            if (!word.isEmpty())
                secondWords.add(word);
        }

        Set<String> commonWords = new LinkedHashSet<>();
        for (String word : first.split("[^\\p{L}\\p{N}_]+"))
        {
            if (!word.isEmpty() && secondWords.contains(word))
                commonWords.add(word);
        }

        if (commonWords.isEmpty())
            System.out.println("No common words found.");
        else
            System.out.println("Common word(s): " + String.join(", ", commonWords));

        sc.close();
    }
}
