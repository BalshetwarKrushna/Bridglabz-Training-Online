
//4. Roll Number Batch Frequency Tally Board
//        Scenario:
//        At SportsMeet check-in, coach Vikram collects team jersey tags ([3, 1, 3, 2, 1, 3, 4]) and counts
//        exactly how many players wear each jersey number in arrival order without repeating any line.
//        Skip any jersey number already printed earlier and count all occurrences of each distinct jersey
//        number.
//1. Avoid Duplicates: Track already-counted jersey positions so each unique number prints once.
//        2. Tally Format: Print '<tag> -> <count> player(s)'.
//        Problem Requirement
//        Count occurrences of each distinct number in a list while printing each number only once.
//        Sample Input
//        Jersey Tags: [3, 1, 3, 2, 1, 3, 4]
//        Sample Output
//        3 -> 3 player(s)
//        1 -> 2 player(s)
//        2 -> 1 player(s)
//        4 -> 1 player(s)

import java.util.Map;
import java.util.HashMap;
public class Main4 {



        public static void main(String[] args) {

            int[] arr = {3, 1, 3, 2, 1, 3, 4};

            Map<Integer, Integer> map = new HashMap<>();

            for (int i = 0; i < arr.length; i++) {
                if (map.containsKey(arr[i])) {
                    map.put(arr[i], map.get(arr[i]) + 1);
                } else {
                    map.put(arr[i], 1);
                }
            }

            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                System.out.println(entry.getKey() + " -> "
                        + entry.getValue() + " player");
            }
        }

}
