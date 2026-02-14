import java.util.HashMap;

public class task10 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Azat", 92);
        map.put("Dana", 77);
        int count = 0;
        for (Integer score : map.values()) {
            if (score >= 80) {
                count++;
            }
        }
        System.out.println("Count >= 80: " + count);
    }
}
