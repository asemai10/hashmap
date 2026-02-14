import java.util.HashMap;

public class task13 {
    public static void main(String[] args) {
        String text = "Mississippi";
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : text.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        System.out.println(map);
    }
}
