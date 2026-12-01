package y2026;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;

public class Day1 {

    static void main() throws IOException {
        List<String> inp = Files.readAllLines(new File("y2026/puzzleInputs/day1").toPath());

        HashMap<Integer, Integer> occurences = new HashMap<>();
        int num;
        int oldCount;

        for (String s : inp) {
            num = Integer.parseInt(s);
            if (occurences.containsKey(num)) {
                oldCount = occurences.get(num);
                occurences.put(num, oldCount+1);
            } else {
                occurences.put(num, 1);
            }
        }


        int[] mostCommon = new int[3];
        int maxKey;

        for (int i = 0; i <= 2; i++) {
            maxKey = -1;
            for (Integer key : occurences.keySet()) {
                if (maxKey == -1 || occurences.get(key) > occurences.get(maxKey)) {
                    maxKey = key;
                }
            }
            mostCommon[i] = maxKey;
            occurences.remove(maxKey);
        }

        int[] leastCommon = new int[3];
        int minKey;

        for (int i = 0; i <= 2; i++) {
            minKey = -1;
            for (Integer key : occurences.keySet()) {
                if (minKey == -1 || occurences.get(key) < occurences.get(minKey)) {
                    minKey = key;
                }
            }
            leastCommon[i] = minKey;
            occurences.remove(minKey);
        }

        int mult = 1;
        for (int i : mostCommon) {
            mult *= i;
        }
        System.out.println("The product of the 3 most common IDs is: " + mult);

        mult = 1;
        for (int i : leastCommon) {
            mult *= i;
        }
        System.out.println("The product of the 3 least common IDs is: " + mult);
    }
}
