import java.util.Scanner;
import java.util.Stack;

public class Backspace_String_Compare_Using_Stack
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        while (true)
        {
            System.out.print("Enter the first string (# means backspace, or type exit): ");
            if (!scanner.hasNextLine())
                break;

            String first = scanner.nextLine();
            if (first.equalsIgnoreCase("exit"))
                break;

            System.out.print("Enter the second string: ");
            if (!scanner.hasNextLine())
                break;

            String second = scanner.nextLine();
            if (second.equalsIgnoreCase("exit"))
                break;

            Stack<Character> firstStack = processString(first);
            Stack<Character> secondStack = processString(second);

            if (firstStack.equals(secondStack))
                System.out.println("Strings are equal after backspacing.");
            else
                System.out.println("Strings are not equal after backspacing.");
        }

        System.out.println("Program ended.");
        scanner.close();
    }

    private static Stack<Character> processString(String text)
    {
        Stack<Character> characters = new Stack<>();

        for (int i = 0; i < text.length(); i++)
        {
            char character = text.charAt(i);

            if (character == '#')
            {
                if (!characters.empty())
                    characters.pop();
            }
            else
            {
                characters.push(character);
            }
        }

        return characters;
    }
}
