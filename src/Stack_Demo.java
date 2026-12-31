import java.util.Stack;
import java.util.Scanner;

public class Stack_Demo
{
    public static void main(String[] args)
    {
        Stack<Integer> stack = new Stack<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do
        {
            System.out.print("\n1. Push");
            System.out.print("2. Pop");
            System.out.print("3. Peek");
            System.out.print("4. Display stack");
            System.out.print("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    push(stack, sc);
                    break;
                case 2:
                    pop(stack);
                    break;
                case 3:
                    peek(stack);
                    break;
                case 4:
                    display(stack);
                    break;
                case 5:
                    System.out.print("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        while (choice != 5);

        sc.close();
    }

    private static void push(Stack<Integer> stack, Scanner sc)
    {
        System.out.print("Enter a value to push: ");
        int value = sc.nextInt();
        stack.push(value);
        System.out.print(value + " pushed onto the stack.");
    }

    private static void pop(Stack<Integer> stack)
    {
        if (stack.isEmpty())
        {
            System.out.print("Stack is underflow; nothing to pop.");
            return;
        }

        System.out.print("Popped element: " + stack.pop());
    }

    private static void peek(Stack<Integer> stack)
    {
        if (stack.isEmpty())
        {
            System.out.print("Stack is underflow; nothing to peek.");
            return;
        }

        System.out.print("Top element: " + stack.peek());
    }

    private static void display(Stack<Integer> stack)
    {
        System.out.println("Stack: " + stack);
    }
}
