import java.util.*;

public class Remove_All_Adjacent_Duplicates_Using_String
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            System.out.print("Enter a string (type exit to quit): ");
            if (!sc.hasNextLine()) break; 

            String input = sc.nextLine();
            if (input.equalsIgnoreCase("exit"))
            {
                break;
            }

            char[] stack = new char[input.length()];
            int top = -1;
            for (int i = 0; i < input.length(); i++)
            {
                char current = input.charAt(i);
                if (top >= 0 && stack[top] == current)
                {
                    top--;
                }
                else
                {
                    stack[++top] = current;
                }
            }

            System.out.print("After removing adjacent duplicates: ");
            for (int i = 0; i <= top; i++)
            {
                System.out.print(stack[i]);
            }
            System.out.println();
        }

        sc.close();
        System.out.println("Program ended.");
    }
}
