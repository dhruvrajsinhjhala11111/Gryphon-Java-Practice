import java.util.Scanner;

public class rotate_string_using_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        char[] characters = str.toCharArray();

        while (characters.length > 0)
        {
            System.out.print("Enter right rotation count (-1 to exit): ");
            int positions = sc.nextInt();

            if (positions == -1)
            {
                break;
            }

            positions %= characters.length;
            if (positions < 0)
            {
                positions += characters.length;
            }

            char[] rotated = new char[characters.length];
            for (int i = 0; i < characters.length; i++)
            {
                rotated[(i + positions) % characters.length] = characters[i];
            }

            str = new String(rotated);
            characters = str.toCharArray();
            System.out.println("Rotated string: " + str);
        }

        sc.close();
    }
}
