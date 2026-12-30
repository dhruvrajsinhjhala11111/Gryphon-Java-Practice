import java.util.Scanner;

public class find_char_of_strings
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        char[] text = sc.nextLine().toCharArray();
        System.out.print("Enter a character to find: ");
        char target = sc.nextLine().charAt(0);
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
        sc.close();
    }
}
