import java.util.HashMap;

public class task12 {
    public static void main(String[] args) {
        String text = "Java is fun and Java is powerful and fun";
        text = text.toLowerCase();
        String[] words = text.split(" ");
        HashMap<String, Integer> map = new HashMap<>();
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println(map);
    }
}
