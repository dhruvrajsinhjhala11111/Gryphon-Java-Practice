import java.util.Scanner;

public class Baseball_Game_Using_Stack
{
    private static final int CAPACITY = 100;
    private static final int[] stack = new int[CAPACITY];
    private static int top = -1;

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a score, +, D, C, or exit:");

        while (scanner.hasNext())
        {
            String operation = scanner.next();

            if (operation.equalsIgnoreCase("exit"))
            {
                break;
            }
            else if (operation.equals("+"))
            {
                if (top < 1)
                {
                    System.out.println("+ needs two previous scores.");
                }
                else
                {
                    push(stack[top] + stack[top - 1]);
                }
            }
            else if (operation.equalsIgnoreCase("D"))
            {
                if (top < 0)
                {
                    System.out.println("D needs one previous score.");
                }
                else
                {
                    push(stack[top] * 2);
                }
            }
            else if (operation.equalsIgnoreCase("C"))
            {
                if (top < 0)
                {
                    System.out.println("C needs one previous score.");
                }
                else
                {
                    System.out.println("Removed score: " + pop());
                }
            }
            else
            {
                try
                {
                    push(Integer.parseInt(operation));
                }
                catch (NumberFormatException exception)
                {
                    System.out.println("Invalid input. Enter a score, +, D, C, or exit.");
                }
            }
        }

        int total = 0;
        for (int i = 0; i <= top; i++)
        {
            total += stack[i];
        }
        System.out.println("Final score: " + total);
        scanner.close();
    }

    private static void push(int score)
    {
        if (top == CAPACITY - 1)
        {
            System.out.println("Stack is full. Cannot add another score.");
            return;
        }

        stack[++top] = score;
        System.out.println("Added score: " + score);
    }

    private static int pop()
    {
        return stack[top--];
    }
}
