import java.util.Scanner;

public class merge_sorted_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the first sorted array: ");
        int n = sc.nextInt();
        int[] first = new int[n];
        for (int i = 0; i < n; i++)
        {
            System.out.print("Enter first array element " + (i + 1) + ": ");
            first[i] = sc.nextInt();
        }

        System.out.print("Enter the number of elements in the second sorted array: ");
        int m = sc.nextInt();
        int[] second = new int[m];
        for (int i = 0; i < m; i++)
        {
            System.out.print("Enter second array element " + (i + 1) + ": ");
            second[i] = sc.nextInt();
        }
        sc.close();

        int[] merged = new int[n + m];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m)
        {
            if (first[i] <= second[j])
            {
                merged[k++] = first[i++];
            }
            else
            {
                merged[k++] = second[j++];
            }
        }

        while (i < n)
        {
            merged[k++] = first[i++];
        }

        while (j < m)
        {
            merged[k++] = second[j++];
        }

        System.out.print("Merged sorted array: ");
        for (int value : merged)
        {
            System.out.print(value + " ");
        }
    }
}
