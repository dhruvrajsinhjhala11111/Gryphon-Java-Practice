import java.util.*;

public class Hash
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<Character, Integer> charPositions = new LinkedHashMap<>();

        System.out.print("Enter a name: ");
        String name = sc.nextLine();

        for (int i = 0; i < name.length(); i++)
        {
            charPositions.put(name.charAt(i), i + 1);
        }

        System.out.println("Character positions:");
        for (Map.Entry<Character, Integer> entry : charPositions.entrySet())
        {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        sc.close();
    }
}
