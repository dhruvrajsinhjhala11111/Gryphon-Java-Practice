import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class QueueDemo
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Queue<Integer> queue = new ArrayDeque<>();

        while (true)
        {
            System.out.println("\n1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display queue");
            System.out.println("5. Exit");

            Integer choice = readInteger(scanner, "Enter your choice: ");
            if (choice == null)
            {
                break;
            }

            switch (choice)
            {
                case 1:
                    Integer value = readInteger(scanner, "Enter a value to enqueue: ");
                    if (value == null)
                    {
                        scanner.close();
                        return;
                    }
                    queue.offer(value);
                    System.out.println(value + " added to the queue.");
                    break;
                case 2:
                    Integer removed = queue.poll();
                    if (removed == null)
                    {
                        System.out.println("Queue is empty; nothing to dequeue.");
                    }
                    else
                    {
                        System.out.println("Dequeued element: " + removed);
                    }
                    break;
                case 3:
                    Integer front = queue.peek();
                    if (front == null)
                    {
                        System.out.println("Queue is empty; nothing to peek.");
                    }
                    else
                    {
                        System.out.println("Front element: " + front);
                    }
                    break;
                case 4:
                    System.out.println(queue.isEmpty() ? "Queue is empty." : "Queue (front to rear): " + queue);
                    break;
                case 5:
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static Integer readInteger(Scanner scanner, String prompt)
    {
        while (true)
        {
            System.out.print(prompt);
            if (!scanner.hasNextLine())
            {
                return null;
            }

            String input = scanner.nextLine().trim();
            try
            {
                return Integer.valueOf(input);
            }
            catch (NumberFormatException exception)
            {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
}
