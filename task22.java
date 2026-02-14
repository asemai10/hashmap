import java.util.*;

public class task22 {
    public static void main(String[] args) {
        String text = "my friend is fun and friend is very supportive and fun";
        String[] words = text.split(" ");
        HashMap<String, Integer> map = new HashMap<>();
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        ArrayList<Map.Entry<String, Integer>> list =
                new ArrayList<>(map.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());
        System.out.println("Top 1: " + list.get(0).getKey());
        System.out.println("Top 2: " + list.get(1).getKey());
    }
}