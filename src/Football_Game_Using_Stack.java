import java.util.Scanner;
import java.util.Stack;

public class Football_Game_Using_Stack
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Stack<Integer> goals = new Stack<>();
        int teamAScore = 0;
        int teamBScore = 0;
        int choice;

        do
        {
            System.out.println("\n1. Team A scores");
            System.out.println("2. Team B scores");
            System.out.println("3. Undo last goal");
            System.out.println("4. Show score");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            if (choice == 1)
            {
                goals.push(1);
                teamAScore++;
                System.out.println("Team A scored!");
            }
            else if (choice == 2)
            {
                goals.push(2);
                teamBScore++;
                System.out.println("Team B scored!");
            }
            else if (choice == 3)
            {
                if (goals.empty())
                {
                    System.out.println("There is no goal to undo.");
                }
                else if (goals.pop() == 1)
                {
                    teamAScore--;
                    System.out.println("Undid Team A's last goal.");
                }
                else
                {
                    teamBScore--;
                    System.out.println("Undid Team B's last goal.");
                }
            }
            else if (choice == 4)
            {
                System.out.println("Score: Team A " + teamAScore + " - " + teamBScore + " Team B");
            }
            else if (choice != 0)
            {
                System.out.println("Invalid choice. Try again.");
            }
        }
        while (choice != 0);

        System.out.println("Game over!");
        scanner.close();
    }
}
