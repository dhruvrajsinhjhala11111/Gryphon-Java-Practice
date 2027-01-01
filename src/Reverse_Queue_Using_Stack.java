import java.util.*;

public class Reverse_Queue_Using_Stack
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> queue = new ArrayDeque<>();

        System.out.print("Enter the number of queue elements: ");
        int size = sc.nextInt();
        if (size < 0)
        {
            System.out.println("Size cannot be negative.");
            sc.close();
            return;
        }

        for (int i = 0; i < size; i++)
        {
            System.out.print("Enter element " + (i + 1) + ": ");
            queue.offer(sc.nextInt());
        }

        System.out.println("Original queue (front to rear): " + queue);
        reverseQueue(queue);
        System.out.println("Reversed queue (front to rear): " + queue);

        sc.close();
    }

    private static void reverseQueue(Queue<Integer> queue)
    {
        Stack<Integer> stack = new Stack<>();
        while (!queue.isEmpty())
        {
            stack.push(queue.poll());
        }
        while (!stack.isEmpty())
        {
            queue.offer(stack.pop());
        }
    }
}
