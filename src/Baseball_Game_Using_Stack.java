import java.util.Scanner;

public class Baseball_Game_Using_Stack
{
    private static final int[] stack = new int[100];
    private static int top = -1;

    public static void main(String[] args) throws NumberFormatException
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter scores, +, D, C, or exit:");

        while (scanner.hasNext())
        {
            String input = scanner.next();

            if (input.equalsIgnoreCase("exit"))
            {
                break;
            }
            else if (input.equals("+"))
            {
                if (top >= 1)
                    push(stack[top] + stack[top - 1]);
                else
                    System.out.println("+ needs two scores.");
            }
            else if (input.equalsIgnoreCase("D"))
            {
                if (top >= 0)
                    push(stack[top] * 2);
                else
                    System.out.println("D needs one score.");
            }
            else if (input.equalsIgnoreCase("C"))
            {
                if (top >= 0)
                    top--;
                else
                    System.out.println("C needs one score.");
            }
            else
            {
                push(Integer.parseInt(input));
            }
        }

        int total = 0;
        for (int i = 0; i <= top; i++)
            total += stack[i];

        System.out.println("Final score: " + total);
        scanner.close();
    }

    private static void push(int score)
    {
        if (top < stack.length - 1)
            stack[++top] = score;
        else
            System.out.println("Stack is full.");
    }
}
