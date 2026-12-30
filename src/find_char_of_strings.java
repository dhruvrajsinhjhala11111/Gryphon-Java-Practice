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
            System.out.print("Enter a character to find: ");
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

            char target = search.charAt(0);
            boolean found = false;
            for (int i = 0; i < text.length; i++)
            {
                if (text[i] == target)
                {
                    System.out.println("Position: " + (i + 1));
                    found = true;
                }
            }

            if (!found) System.out.println("Character not found.");
        }

        sc.close();
    }
}
