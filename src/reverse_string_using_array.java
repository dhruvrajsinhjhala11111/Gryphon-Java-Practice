import java.util.Scanner;

public class reverse_string_using_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        char[] characters = str.toCharArray();

        for (int i = characters.length - 1; i >= 0; i--)
        {
            System.out.print(characters[i]);
        }

        sc.close();
    }
}
