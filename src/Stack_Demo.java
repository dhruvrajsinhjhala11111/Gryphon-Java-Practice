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
            System.out.println("\n1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display stack");
            System.out.println("5. Exit");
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
                    System.out.println("Exiting.");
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
        System.out.println(value + " pushed onto the stack.");
    }

    private static void pop(Stack<Integer> stack)
    {
        if (stack.isEmpty())
        {
            System.out.println("Stack is empty; nothing to pop.");
            return;
        }

        System.out.println("Popped element: " + stack.pop());
    }

    private static void peek(Stack<Integer> stack)
    {
        if (stack.isEmpty())
        {
            System.out.println("Stack is empty.");
            return;
        }

        System.out.println("Top element: " + stack.peek());
    }

    private static void display(Stack<Integer> stack)
    {
        System.out.println("Stack: " + stack);
    }
}
