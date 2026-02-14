import java.util.*;

public class task21 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 90);
        map.put("Azat", 85);
        map.put("Dana", 90);

        HashMap<Integer, ArrayList<String>> newMap = new HashMap<>();
        for (String key : map.keySet()) {
            int score = map.get(key);
            newMap.putIfAbsent(score, new ArrayList<>());
            newMap.get(score).add(key);
        }
        System.out.println(newMap);
    }
}
