import java.util.HashMap;
import java.util.Map;

public class task11 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Azat", 92);
        map.put("Dana", 92);
        map.put("Mira", 77);
        int max = 0;

        for (Integer score : map.values()) {
            if (score > max) {
                max = score;
            }
        }
        System.out.println("Max score: " + max);
        System.out.println("Student(s) with max score:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == max) {
                System.out.println(entry.getKey());
            }
        }
    }
}