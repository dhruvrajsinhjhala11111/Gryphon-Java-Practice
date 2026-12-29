import java.util.Scanner;

public class sum_of_digits_for_number_loop
{
    public static void main(String[] args) throws NumberFormatException
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            System.out.print("Enter a number (or type exit to quit): ");
            String input = sc.next();
            if (input.equalsIgnoreCase("exit"))
            {
                break;
            }

            Scanner inputScanner = new Scanner(input);
            if (!inputScanner.hasNextInt())
            {
                System.out.println("Please enter a valid integer or type exit.");
                inputScanner.close();
                continue;
            }
            inputScanner.close();

            int n = Integer.parseInt(input);
            int sum = 0;
            for (int i = 0; i <= n; i++)
            {
                sum += i;
            }
            System.out.println(sum);
        }

        sc.close();
    }
}
