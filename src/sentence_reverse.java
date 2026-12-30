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
        if (sentence == null) {
            return "";
        }

        char[] characters = sentence.toCharArray();
        int left = 0;
        int right = characters.length - 1;

        while (left < right) {
            char temp = characters[left];
            characters[left] = characters[right];
            characters[right] = temp;
            left++;
            right--;
        }

        return new String(characters);
    }
}
