import java.util.*;
public class Reverse_Queue_Using_Stack
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String str = sc.nextLine();
        Stack stack = new Stack();
        stack.push(str);
        System.out.println("Enter the string: ");
        str = sc.nextLine();
        stack.push(str);
        System.out.println("Enter the string: ");
        str = sc.nextLine();
        stack.push(str);
        System.out.println("Enter the string: ");
        str = sc.nextLine();
    }
}
