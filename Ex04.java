import java.util.*;

public class Ex04 {
    public static void main(String[] args) {
        List<String> diseases = Arrays.asList("Cúm A", "Sốt xuất huyết", "Cúm A", "Covid-19", "Cúm A", "Sốt xuất huyết");

        TreeMap<String, Integer> stats = new TreeMap<>();

        for (String disease : diseases) {
            if (stats.containsKey(disease)) {
                stats.put(disease, stats.get(disease) + 1);
            } else {
                stats.put(disease, 1);
            }
        }

        System.out.println("Báo cáo ca bệnh:");
        for (Map.Entry<String, Integer> entry : stats.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}
