import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Baseball_Game_Using_Stack
{
    public static void main(String[] args) throws NumberFormatException
    {
        Scanner scanner = new Scanner(System.in);
        Deque<Integer> scores = new ArrayDeque<>();
        boolean playing = true;

        while (playing)
        {
            System.out.print("Enter a score, +, D, C, R (result), or exit: ");
            if (!scanner.hasNext())
                break;

            if (scanner.hasNextInt())
            {
                int score = scanner.nextInt();
                scores.push(score);
                System.out.println("Added score: " + score);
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
                        System.out.println("Added the sum of the last two scores.");
                    }
                    else
                    {
                        System.out.println("+ needs two scores.");
                    }
                    break;
                case "D":
                    if (!scores.isEmpty())
                    {
                        scores.push(scores.peek() * 2);
                        System.out.println("Added double the last score.");
                    }
                    else
                        System.out.println("D needs one score.");
                    break;
                case "C":
                    if (!scores.isEmpty())
                    {
                        System.out.println("Removed score: " + scores.peek());
                        scores.pop();
                    }
                    else
                        System.out.println("C needs one score.");
                    break;
                case "R":
                case "RESULT":
                    System.out.println("Current result: " + getTotal(scores));
                    break;
                default:
                    System.out.println("Invalid input. Enter a score, +, D, C, R, or exit.");
                    break;
            }
        }

        System.out.println("Final score: " + getTotal(scores));
        scanner.close();
    }

    private static int getTotal(Deque<Integer> scores)
    {
        int total = 0;
        for (int score : scores)
            total += score;
        return total;
    }
}
