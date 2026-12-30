import java.util.Scanner;

public class rotate_string_using_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.print("Enter rotation count: ");
        int positions = sc.nextInt();

        char[] characters = str.toCharArray();
        if (characters.length == 0)
        {
            sc.close();
            return;
        }

        positions %= characters.length;
        char[] rotated = new char[characters.length];

        for (int i = 0; i < characters.length; i++)
        {
            rotated[(i + positions) % characters.length] = characters[i];
        }

        System.out.print("Rotated string: " + new String(rotated));
        sc.close();
    }
}
