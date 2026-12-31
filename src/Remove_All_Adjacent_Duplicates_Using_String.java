import java.util.Scanner;

public class Remove_All_Adjacent_Duplicates_Using_String
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine())
        {
            System.out.print("Enter a string (type exit to quit): ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("exit"))
            {
                break;
            }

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
            System.out.println("After removing adjacent duplicates: " + result);
        }
        sc.close();
        System.out.println("Program ended.");
    }
}
