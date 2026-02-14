import java.util.HashMap;

public class task15 {
    public static void main(String[] args) {
        String text = "swiss";
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : text.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (char c : text.toCharArray()) {
            if (map.get(c) == 1) {
                System.out.println(c);
                return;
            }
        }
        System.out.println("None");
    }
}

