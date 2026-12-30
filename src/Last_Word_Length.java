import java.util.Scanner;

public class Last_Word_Length
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        char[] characters = sentence.toCharArray();

        int length = 0;
        for (int i = characters.length - 1; i >= 0; i--)
        {
            if (characters[i] == ' ')
            {
                if (length > 0)
                {
                    break;
                }
            }
            else
            {
                length++;
            }
        }

        System.out.println("Length of last word: " + length);
        sc.close();
    }
}
