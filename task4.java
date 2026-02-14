import java.util.HashMap;

public class task4 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Azat", 92);
        Integer removed = map.remove("Azat");
        System.out.println(removed != null);

        Integer removed2 = map.remove("NonExisting");
        System.out.println(removed2 != null);
    }
}
