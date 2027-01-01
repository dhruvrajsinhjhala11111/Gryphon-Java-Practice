import java.util.*;

public class Reverse_Queue_Using_Stack
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> queue = new ArrayDeque<>();

        while (true)
        {
            System.out.println("\n1. Add element  2. Reverse queue  3. Display queue  4. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt())
            {
                break;
            }

            switch (sc.nextInt())
            {
                case 1:
                    System.out.print("Enter value: ");
                    if (!sc.hasNextInt())
                    {
                        sc.close();
                        return;
                    }
                    queue.offer(sc.nextInt());
                    break;
                case 2:
                    reverseQueue(queue);
                    System.out.println("Queue reversed.");
                    break;
                case 3:
                    System.out.println("Queue (front to rear): " + queue);
                    break;
                case 4:
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }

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
