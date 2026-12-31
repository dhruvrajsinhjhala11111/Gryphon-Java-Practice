import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class unique_element_from_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many elements should the array contain? ");
        int n = sc.nextInt();
        if (n <= 0)
        {
            System.out.println("The array must contain at least one element.");
            sc.close();
            return;
        }

        int[] arr = new int[n];
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i < n; i++)
        {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
            counts.put(arr[i], counts.getOrDefault(arr[i], 0) + 1);
        }
        sc.close();

        Integer unique = null;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet())
        {
            if (entry.getValue() == 1)
            {
                if (unique != null)
                {
                    System.out.println("More than one unique element was found.");
                    return;
                }
                unique = entry.getKey();
            }
        }

        if (unique == null)
        {
            System.out.println("No unique element was found.");
        }
        else
        {
            System.out.println("Unique element in the array: " + unique);
        }
    }
}
