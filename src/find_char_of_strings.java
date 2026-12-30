import java.util.Scanner;

public class find_char_of_strings
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            System.out.print("Enter a string (exit to stop): ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("exit"))
            {
                break;
            }

            char[] text = input.toCharArray();
            System.out.println("Total length: " + text.length);
            System.out.print("Enter a word to find: ");
            String search = sc.nextLine();
            if (search.equalsIgnoreCase("exit"))
            {
                break;
            }

            if (search.isEmpty())
            {
                System.out.println("Please enter a character.");
                continue;
            }

            char[] word = search.toCharArray();
            int position = -1;
            for (int i = 0; i <= text.length - word.length; i++)
            {
                int j = 0;
                while (j < word.length && text[i + j] == word[j])
                {
                    j++;
                }
                if (j == word.length)
                {
                    position = i + 1;
                    break;
                }
            }

            if (position == -1)
                System.out.println("Word not found.");
            else
                System.out.println("Word found at position: " + position);
        }

        sc.close();
    }
}
