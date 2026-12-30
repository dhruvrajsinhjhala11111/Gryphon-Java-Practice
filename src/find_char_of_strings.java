import java.util.Scanner;

public class find_char_of_strings
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String text = sc.nextLine();
        System.out.print("Enter a character to find: ");
        String search = sc.nextLine();

        if (search.isEmpty())
        {
            System.out.println("Please enter a character.");
        }
        else
        {
            int position = text.indexOf(search.charAt(0));
            if (position == -1)
                System.out.println("Character not found.");
            else
                System.out.println("Character found at position: " + (position + 1));
        }

        sc.close();
    }
}
