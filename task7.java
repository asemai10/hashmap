import java.util.HashMap;

public class task7 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.putIfAbsent("Aida", 90);
        map.putIfAbsent("Mira", 88);

        System.out.println(map);
    }
}
