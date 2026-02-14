import java.util.HashMap;

public class task2 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Azat", 92);
        map.put("Dana", 77);
        System.out.println(map.get("Aida"));
        System.out.println(map.get("Mira"));

        if (map.containsKey("Mira")) {
            System.out.println("Mira found");
        } else {
            System.out.println("Mira not found");
        }
    }
}
