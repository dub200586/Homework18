package Task1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> newList = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 8, 7, 8, 10));

        newList.stream()
                .distinct()
                .filter(l -> l % 2 == 0)
                .reduce(Integer::sum)
                .ifPresent(System.out::println);
    }
}
