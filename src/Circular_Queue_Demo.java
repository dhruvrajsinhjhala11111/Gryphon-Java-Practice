import java.util.Scanner;

public class Circular_Queue_Demo
{
    private static final int CAPACITY = 5;
    private static final int[] queue = new int[CAPACITY];
    private static int front = 0;
    private static int rear = -1;
    private static int size = 0;

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            System.out.println("\n1. Enqueue  2. Dequeue  3. Peek  4. Display  5. Exit");
            Integer choice = readInt(sc, "Choice: ");
            if (choice == null || choice == 5)
            {
                break;
            }

            switch (choice)
            {
                case 1:
                    Integer value = readInt(sc, "Value: ");
                    if (value == null)
                    {
                        sc.close();
                        return;
                    }
                    enqueue(value);
                    break;
                case 2:
                    dequeue();
                    break;
                case 3:
                    if (size == 0)
                    {
                        System.out.println("Queue is empty.");
                    }
                    else
                    {
                        System.out.println("Front: " + queue[front]);
                    }
                    break;
                case 4:
                    display();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    private static void enqueue(int value)
    {
        if (size == CAPACITY)
        {
            System.out.println("Queue is full.");
            return;
        }
        rear = (rear + 1) % CAPACITY;
        queue[rear] = value;
        size++;
        System.out.println(value + " added.");
    }

    private static void dequeue()
    {
        if (size == 0)
        {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.println("Removed: " + queue[front]);
        front = (front + 1) % CAPACITY;
        size--;
    }

    private static void display()
    {
        if (size == 0)
        {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.print("Queue (front to rear): ");
        for (int i = 0; i < size; i++)
        {
            System.out.print(queue[(front + i) % CAPACITY] + " ");
        }
        System.out.println();
    }

    private static Integer readInt(Scanner sc, String prompt)
    {
        while (true)
        {
            System.out.print(prompt);
            if (!sc.hasNext())
            {
                return null;
            }
            if (sc.hasNextInt())
            {
                return sc.nextInt();
            }
            sc.next();
            System.out.println("Enter an integer.");
        }
    }
}
