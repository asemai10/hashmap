import java.util.HashMap;

public class task8 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.replace("Aida", 85, 86);
        map.replace("Aida", 91);
        map.replace("NoName", 50);
        System.out.println(map);
    }
}