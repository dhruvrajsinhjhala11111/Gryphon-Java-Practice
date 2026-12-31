import java.util.*;

public class Remove_All_Adjacent_Duplicates_Using_String
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String 1: ");
        String s1 = sc.nextLine();
        System.out.println("Enter String 2: ");
        String s2 = sc.nextLine();
        sc.close();

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s1.length(); i++)
        {
            char current = s1.charAt(i);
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
        System.out.println("String 1 after removing adjacent duplicates: " + result);

        result.setLength(0);
        for (int i = 0; i < s2.length(); i++)
        {
            char current = s2.charAt(i);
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
        System.out.println("String 2 after removing adjacent duplicates: " + result);
    }
}
