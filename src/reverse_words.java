import java.util.*;

public class reverse_words
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        char[] characters = sentence.toCharArray();

        int start = 0;
        for (int i = 0; i <= characters.length; i++)
        {
            if (i == characters.length || characters[i] == ' ')
            {
                int left = start;
                int right = i - 1;
                while (left < right)
                {
                    char temp = characters[left];
                    characters[left] = characters[right];
                    characters[right] = temp;
                    left++;
                    right--;
                }
                start = i + 1;
            }
        }

        System.out.println(characters);
        sc.close();
    }
}
