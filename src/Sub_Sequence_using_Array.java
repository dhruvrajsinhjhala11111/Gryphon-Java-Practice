import java.util.*;

public class Sub_Sequence_using_Array
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the number of words: ");
        int n = in.nextInt();

        if (n < 0)
        {
            System.out.println("The number of words cannot be negative.");
            in.close();
            return;
        }

        String[] words = new String[n];
        System.out.println("Enter " + n + " words:");
        for (int i = 0; i < n; i++)
        {
            words[i] = in.next();
        }

        System.out.println("Subsequences:");
        printSubsequences(words, 0, new ArrayList<String>());
        in.close();
    }

    private static void printSubsequences(String[] words, int index, List<String> current)
    {
        if (index == words.length)
        {
            System.out.println(current.isEmpty() ? "(empty)" : String.join(" ", current));
            return;
        }

        current.add(words[index]);
        printSubsequences(words, index + 1, current);
        current.remove(current.size() - 1);
        printSubsequences(words, index + 1, current);
    }
}
