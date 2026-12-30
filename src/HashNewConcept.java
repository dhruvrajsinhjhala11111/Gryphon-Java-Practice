import java.util.*;

public class HashNewConcept
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = scanner.nextLine();
        System.out.print("Enter second string: ");
        String s2 = scanner.nextLine();

        System.out.print(areAnagrams(s1, s2) ? "Anagrams" : "Not anagrams");
        scanner.close();
    }

    private static boolean areAnagrams(String s1, String s2)
    {
        HashMap<Character, Integer> counts = new HashMap<>();
        for (char c : s1.toCharArray())
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        for (char c : s2.toCharArray())
            counts.put(c, counts.getOrDefault(c, 0) - 1);
        return counts.values().stream().allMatch(count -> count == 0);
    }
}
