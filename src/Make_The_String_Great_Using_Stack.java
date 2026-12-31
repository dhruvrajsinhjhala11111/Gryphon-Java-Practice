import java.util.Scanner;
import java.util.Stack;

public class Make_The_String_Great_Using_Stack
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < text.length(); i++)
        {
            char current = text.charAt(i);

            if (!stack.empty() && Math.abs(stack.peek() - current) == 32)
                stack.pop();
            else
                stack.push(current);
        }

        StringBuilder result = new StringBuilder();
        for (char character : stack)
            result.append(character);

        System.out.println("Great string: " + result);
        scanner.close();
    }
}
