import java.util.Scanner;

public class unique_element_from_array
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int unique = 0;
        for (int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
            unique ^= arr[i];
        }
        System.out.print("Unique element in the array: " + unique);
        sc.close();
    }
}
