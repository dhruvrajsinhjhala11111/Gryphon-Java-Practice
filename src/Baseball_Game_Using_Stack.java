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
        boolean playing = true;

        while (scanner.hasNext() && playing)
        {
            if (scanner.hasNextInt())
            {
                scores.push(scanner.nextInt());
                continue;
            }

            String input = scanner.next();

            switch (input.toUpperCase())
            {
                case "EXIT":
                    playing = false;
                    break;
                case "+":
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
                    break;
                case "D":
                    if (!scores.isEmpty())
                        scores.push(scores.peek() * 2);
                    else
                        System.out.println("D needs one score.");
                    break;
                case "C":
                    if (!scores.isEmpty())
                        scores.pop();
                    else
                        System.out.println("C needs one score.");
                    break;
                default:
                    System.out.println("Invalid input. Enter a score, +, D, C, or exit.");
                    break;
            }
        }

        int total = 0;
        for (int score : scores)
            total += score;

        System.out.println("Final score: " + total);
        scanner.close();
    }
}
