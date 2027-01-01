import java.util.Scanner;

public class Linked_List_Demo
{
    private static Node head;

    private static class Node
    {
        int value;
        Node next;

        Node(int value)
        {
            this.value = value;
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            System.out.println("\n1. Add  2. Delete  3. Search  4. Display  5. Exit");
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
                    add(value);
                    break;
                case 2:
                    value = readInt(sc, "Value to delete: ");
                    if (value == null)
                    {
                        sc.close();
                        return;
                    }
                    System.out.println(delete(value) ? "Deleted." : "Value not found.");
                    break;
                case 3:
                    value = readInt(sc, "Value to search: ");
                    if (value == null)
                    {
                        sc.close();
                        return;
                    }
                    System.out.println(contains(value) ? "Value found." : "Value not found.");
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

    private static void add(int value)
    {
        Node node = new Node(value);
        if (head == null)
        {
            head = node;
            return;
        }

        Node current = head;
        while (current.next != null)
        {
            current = current.next;
        }
        current.next = node;
    }

    private static boolean delete(int value)
    {
        if (head == null)
        {
            return false;
        }
        if (head.value == value)
        {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null && current.next.value != value)
        {
            current = current.next;
        }
        if (current.next == null)
        {
            return false;
        }
        current.next = current.next.next;
        return true;
    }

    private static boolean contains(int value)
    {
        for (Node current = head; current != null; current = current.next)
        {
            if (current.value == value)
            {
                return true;
            }
        }
        return false;
    }

    private static void display()
    {
        if (head == null)
        {
            System.out.println("List is empty.");
            return;
        }

        System.out.print("List: ");
        for (Node current = head; current != null; current = current.next)
        {
            System.out.print(current.value + " -> ");
        }
        System.out.println("null");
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
