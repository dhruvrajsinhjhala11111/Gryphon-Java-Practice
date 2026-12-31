import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class unique_element_from_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        if (n <= 0)
        {
            System.out.print("The array must contain at least one element.");
            sc.close();
            return;
        }

        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i < n; i++)
        {
            int value = sc.nextInt();
            counts.put(value, counts.getOrDefault(value, 0) + 1);
        }
        sc.close();

        Integer unique = null;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet())
        {
            if (entry.getValue() == 1)
            {
                if (unique != null)
                {
                    System.out.print("More than one unique element was found.");
                    return;
                }
                unique = entry.getKey();
            }
        }

        if (unique == null)
        {
            System.out.print("No unique element was found.");
        }
        else
        {
            System.out.print("Unique element in the array: " + unique);
        }
    }
}
