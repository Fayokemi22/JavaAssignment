import java.util.HashMap;
import java.util.Map;

public class Word {
    public static void main(String[] args) {

        String[] words = {"is", "this", "is", "a"};

        Map<String, Integer> counts = new HashMap<>();

        for (String w : words) {
            if (counts.containsKey(w)) {
                counts.put(w, counts.get(w) + 1);
            } else {
                counts.put(w, 1);
            }
        }

        System.out.println(counts.get("is"));
    }
}