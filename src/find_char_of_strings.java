import java.util.Scanner;

public class find_char_of_strings
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.nextLine();
        System.out.print("Enter a character to find: ");
        String input = sc.nextLine();

        if (input.isEmpty())
        {
            System.out.println("Please enter a character.");
            sc.close();
            return;
        }

        char target = input.charAt(0);
        char[] characters = text.toCharArray();
        int[] positions = new int[characters.length];
        int count = 0;

        for (int i = 0; i < characters.length; i++)
        {
            if (characters[i] == target)
            {
                positions[count++] = i + 1;
            }
        }

        if (count == 0)
        {
            System.out.println("Character not found.");
        }
        else
        {
            System.out.print("Character found at positions: ");
            for (int i = 0; i < count; i++)
            {
                System.out.print(positions[i]);
                if (i < count - 1)
                {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
