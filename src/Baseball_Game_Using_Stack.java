import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Baseball_Game_Using_Stack
{
    public static void main(String[] args) throws NumberFormatException
    {
        Scanner scanner = new Scanner(System.in);
        Deque<Integer> scores = new ArrayDeque<>();
        System.out.println("Enter scores, +, D, C, or exit:");

        while (scanner.hasNext())
        {
            String input = scanner.next();

            if (input.equalsIgnoreCase("exit"))
            {
                break;
            }
            else if (input.equals("+"))
            {
                if (scores.size() >= 2)
                {
                    int lastScore = scores.pop();
                    int previousScore = scores.peek();
                    scores.push(lastScore);
                    scores.push(lastScore + previousScore);
                }
                else
                {
                    System.out.println("+ needs two scores.");
                }
            }
            else if (input.equalsIgnoreCase("D"))
            {
                if (!scores.isEmpty())
                    scores.push(scores.peek() * 2);
                else
                    System.out.println("D needs one score.");
            }
            else if (input.equalsIgnoreCase("C"))
            {
                if (!scores.isEmpty())
                    scores.pop();
                else
                    System.out.println("C needs one score.");
            }
            else
            {
                scores.push(Integer.parseInt(input));
            }
        }

        int total = 0;
        for (int score : scores)
            total += score;

        System.out.println("Final score: " + total);
        scanner.close();
    }
}
