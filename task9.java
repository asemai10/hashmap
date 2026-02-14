import java.util.HashMap;

public class task9 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Dana", 80);
        for (String key : map.keySet()) {
            System.out.println("Key: " + key);
        }
        for (Integer value : map.values()) {
            System.out.println("Value: " + value);
        }
        for (String key : map.keySet()) {
            System.out.println(key + " = " + map.get(key));
        }
    }
}

