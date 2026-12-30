import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class find_char_of_strings
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String text = sc.nextLine();
        System.out.print("Enter the word to find: ");
        String search = sc.nextLine();

        if (search.isEmpty())
        {
            System.out.println("Please enter a word to find.");
        }
        else
        {
            Pattern wordPattern = Pattern.compile(
                    "(?<![\\p{L}\\p{N}_])" + Pattern.quote(search) + "(?![\\p{L}\\p{N}_])");
            Matcher matcher = wordPattern.matcher(text);
            if (!matcher.find())
                System.out.println("Word not found.");
            else
                System.out.println("Word found at position: " + (matcher.start() + 1));
        }

        sc.close();
    }
}
