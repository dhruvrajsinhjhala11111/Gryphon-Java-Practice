import java.util.Scanner;

public class find_char_of_strings
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String text = sc.nextLine();
        System.out.print("Enter the second string: ");
        String search = sc.nextLine();

        if (search.isEmpty())
        {
            System.out.println("The second string cannot be empty.");
        }
        else
        {
            int position = text.indexOf(search);
            if (position == -1)
                System.out.println("Second string not found in the first string.");
            else
                System.out.println("Second string found at position: " + (position + 1));
        }

        sc.close();
    }
}
