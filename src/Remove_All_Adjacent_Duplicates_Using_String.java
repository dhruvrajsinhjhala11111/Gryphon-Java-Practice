import java.util.Scanner;

public class Remove_All_Adjacent_Duplicates_Using_String
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String 1: ");
        String s1 = sc.nextLine();
        System.out.println("Enter String 2: ");
        String s2 = sc.nextLine();
        sc.close();

        System.out.println("String 1 after removing adjacent duplicates: "
                + removeAdjacentDuplicates(s1));
        System.out.println("String 2 after removing adjacent duplicates: "
                + removeAdjacentDuplicates(s2));
    }

    private static String removeAdjacentDuplicates(String input)
    {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < input.length(); i++)
        {
            char current = input.charAt(i);
            int last = result.length() - 1;
            if (last >= 0 && result.charAt(last) == current)
            {
                result.deleteCharAt(last);
            }
            else
            {
                result.append(current);
            }
        }
        return result.toString();
    }
}
