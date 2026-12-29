public class sum_of_all_numbers_in_array
{
    public static void main(String[] args)
    {
        int[] arr = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int i = 0; i < arr.length; i++)
        {
            sum += arr[i];
        }
        System.out.print("Sum of all numbers in the array: " + sum);
    }
}
