import java.util.EmptyStackException;
import java.util.Scanner;

public class Stack_Demo
{
    private static final int CAPACITY = 100;
    private static final int[] stack = new int[CAPACITY];
    private static int top = -1;

    public static void main(String[] args) throws StackOverflowError, EmptyStackException
    {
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
                    push(sc);
                    break;
                case 2:
                    pop();
                    break;
                case 3:
                    peek();
                    break;
                case 4:
                    display();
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

    private static void push(Scanner sc)
    {
        if (top == CAPACITY - 1)
        {
            System.out.println("Stack overflow; cannot push another element.");
            return;
        }

        System.out.print("Enter a value to push: ");
        int value = sc.nextInt();
        stack[++top] = value;
        System.out.println(value + " pushed onto the stack.");
    }

    private static void pop()
    {
        if (top == -1)
        {
            System.out.println("Stack underflow; nothing to pop.");
            return;
        }

        System.out.println("Popped element: " + stack[top--]);
    }

    private static void peek()
    {
        if (top == -1)
        {
            System.out.println("Stack is empty; nothing to peek.");
            return;
        }

        System.out.println("Top element: " + stack[top]);
    }

    private static void display()
    {
        if (top == -1)
        {
            System.out.println("Stack is empty.");
            return;
        }

        System.out.print("Stack (top to bottom): ");
        for (int i = top; i >= 0; i--)
        {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}
