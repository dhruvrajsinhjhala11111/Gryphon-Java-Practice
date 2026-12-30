import java.util.*;

public class Sub_Sequence_using_Array
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number of words you want to enter:  ");
        int n = in.nextInt();
        System.out.println("Enter the words you want to enter:  ");
        String word = in.next();
        String[] words = new String[n];
        for (int i = 0; i < n; i++)
            words[i] = in.next();

    }
}
