import java.util.Scanner;

public class sentence_reverse
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        System.out.println(reverseSentence(sentence));
        sc.close();
    }

    public static String reverseSentence(String sentence)
    {
        if (sentence == null)
        {
            return "";
        }

        String[] words = sentence.trim().split("\\s+");
        if (sentence.trim().isEmpty())
        {
            return "";
        }

        String[] reversed = new String[words.length];
        for (int i = 0; i < words.length; i++)
        {
            reversed[i] = words[words.length - 1 - i];
        }

        return String.join(" ", reversed);
    }
}
