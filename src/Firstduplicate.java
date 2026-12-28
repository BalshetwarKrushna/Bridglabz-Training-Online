import java.util.HashMap;

public class Firstduplicate {
    public static void main(String[] args) {

        int[] codes = {4, 7, 2, 7, 9, 2, 5};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < codes.length; i++) {

            if (map.containsKey(codes[i])) {
                System.out.println("First Repeat Found: "
                        + codes[i] + " (at Position "
                        + (i + 1) + ")");
                return;
            }

            map.put(codes[i], i + 1);
        }

        System.out.println("No Repeating Element");
    }
}