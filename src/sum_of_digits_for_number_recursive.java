import java.util.Scanner;

public class sum_of_digits_for_number_recursive
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        repeat(sc);
        sc.close();
    }

    private static void repeat(Scanner sc)
    {
        System.out.print("Enter a number (or type exit to quit): ");
        if (sc.hasNextInt())
        {
            System.out.println(sumTo(sc.nextInt()));
        }
        else
        {
            String input = sc.next();
            if (input.equalsIgnoreCase("exit"))
            {
                return;
            }
            else
            {
                System.out.println("Please enter a valid integer or type exit.");
            }
        }
        repeat(sc);
    }

    private static int sumTo(int n)
    {
        if (n <= 0) return 0;
        return n + sumTo(n - 1);
    }
}
