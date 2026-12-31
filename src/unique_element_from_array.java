public class unique_element_from_array
{
    public static void main(String[] args)
    {
        int[] arr = {1, 2, 3, 2, 1};
        int unique = 0;
        for (int i = 0; i < arr.length; i++)
        {
            unique ^= arr[i];
        }
        System.out.print("Unique element in the array: " + unique);
    }
}
