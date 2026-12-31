import java.util.*;

public class Reverse_string_using_stack
{
    public static void main(String[] args) throws EmptyStackException, IllegalStateException
    {
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.print("Enter a string: ");
            String input = sc.nextLine();
            sc.close();

            char[] stack = new char[input.length()];
            int top = -1;

            for (int i = 0; i < input.length(); i++) {
                stack[++top] = input.charAt(i);
            }

            System.out.print("Reversed string: ");
            while (top >= 0) {
                System.out.print(stack[top--]);
            }
            System.out.println();
        }
    }
}
