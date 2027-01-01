import java.util.*;

public class QueueDemo
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        while (true)
        {
            Queue<Integer> queue = new ArrayDeque<>();
            boolean exitRequested = false;

            while (!exitRequested)
            {
                System.out.println("\n1. Enqueue");
                System.out.println("2. Dequeue");
                System.out.println("3. Peek");
                System.out.println("4. Display queue");
                System.out.println("5. Exit");

                Integer choice = readInteger(scanner, "Enter your choice: ");
                if (choice == null)
                {
                    scanner.close();
                    return;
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
                        exitRequested = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }

            Boolean restart = readYesNo(scanner, "Restart the program? (y/n): ");
            if (restart == null || !restart)
            {
                break;
            }
        }

        scanner.close();
    }

    private static Boolean readYesNo(Scanner scanner, String prompt)
    {
        while (true)
        {
            System.out.print(prompt);
            if (!scanner.hasNextLine())
            {
                return null;
            }

            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes"))
            {
                return true;
            }
            if (answer.equalsIgnoreCase("n") || answer.equalsIgnoreCase("no"))
            {
                return false;
            }
            System.out.println("Please enter y or n.");
        }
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
