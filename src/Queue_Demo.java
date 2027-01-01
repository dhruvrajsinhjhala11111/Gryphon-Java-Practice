import java.util.*;

public class Queue_Demo
{
    public static void main(String[] args) throws NumberFormatException
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            Queue<Integer> queue = new ArrayDeque<>();
            Integer choice;

            do
            {
                System.out.println("\n1.Enqueue  2.Dequeue  3.Peek  4.Display  5.Exit");
                choice = readInteger(sc, "Choice: ");
                if (choice == null)
                {
                    sc.close();
                    return;
                }

                switch (choice)
                {
                    case 1:
                        Integer value = readInteger(sc, "Value: ");
                        if (value == null)
                        {
                            sc.close();
                            return;
                        }
                        queue.offer(value);
                        break;
                    case 2:
                        System.out.println(queue.isEmpty() ? "Queue is empty." : "Removed: " + queue.poll());
                        break;
                    case 3:
                        System.out.println(queue.isEmpty() ? "Queue is empty." : "Front: " + queue.peek());
                        break;
                    case 4:
                        System.out.println("Queue: " + queue);
                        break;
                    case 5:
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
            while (choice != 5);

            System.out.print("Restart? (y/n): ");
            if (!sc.hasNextLine() || !sc.nextLine().trim().equalsIgnoreCase("y"))
            {
                break;
            }
        }

        sc.close();
    }

    private static Integer readInteger(Scanner sc, String prompt) throws NumberFormatException
    {
        System.out.print(prompt);
        return sc.hasNextLine() ? Integer.valueOf(sc.nextLine().trim()) : null;
    }
}
