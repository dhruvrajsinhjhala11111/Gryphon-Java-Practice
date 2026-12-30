import java.util.Scanner;

public class sentence_reverse
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        char[] chars = sentence.toCharArray();
        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < chars.length; i++)
        {
            if (chars[i] != ' ')
            {
                if (!inWord)
                {
                    count++;
                    inWord = true;
                }
            }
            else
            {
                inWord = false;
            }
        }

        for (int i = 0; i < chars.length / 2; i++)
        {
            char temp = chars[i];
            chars[i] = chars[chars.length - 1 - i];
            chars[chars.length - 1 - i] = temp;
        }

        System.out.println("Character count: " + chars.length);
        System.out.println("Word count: " + count);
        System.out.println(chars);
        sc.close();
    }
}
