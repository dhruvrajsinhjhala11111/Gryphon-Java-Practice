import java.util.Scanner;

public class unique_element_from_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        if (n <= 0)
        {
            System.out.println("The array must contain at least one element.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
        {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }
        sc.close();

        for (int value : arr)
        {
            int count = 0;
            for (int other : arr)
            {
                if (value == other)
                {
                    count++;
                }
            }

            if (count == 1)
            {
                System.out.println("Unique element in the array: " + value);
                return;
            }
        }

        System.out.println("No unique element was found.");
    }
}
