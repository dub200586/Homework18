package Task2;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        HashMap<Integer, String> map = getNameMap();
        Set<Integer> ids = new HashSet<>();
        Collections.addAll(ids, 1, 2, 5, 8, 9, 13);

        List<String> newMap = map.entrySet().stream()
                .filter(e -> ids.contains(e.getKey()))
                .filter(e -> e.getValue().length() % 2 != 0)
                .map(e -> new StringBuilder(e.getValue()).reverse().toString())
                .toList();

        System.out.println(newMap);
    }

    private static HashMap<Integer, String> getNameMap() {
        HashMap<Integer, String> names = new HashMap<Integer, String>();
        names.put(1, "Tolia");
        names.put(2, "Kostia");
        names.put(3, "Dima");
        names.put(4, "Vika");
        names.put(5, "Sasha");
        names.put(6, "Jora");
        names.put(7, "Dasha");
        names.put(8, "Masha");
        names.put(9, "Lera");
        names.put(10, "Natasha");
        names.put(11, "Kolia");
        names.put(12, "Petia");
        names.put(13, "Zina");

        return names;
    }
}
