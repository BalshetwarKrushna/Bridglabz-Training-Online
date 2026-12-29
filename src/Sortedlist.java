import java.util.TreeSet;

public class Sortedlist {
    public static void main(String[] args) {

        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 30, 30, 40, 50};

        TreeSet<Integer> set = new TreeSet<>();
        TreeSet<Integer> result = new TreeSet<>();

        for (int i = 0; i < a.length; i++) {
            set.add(a[i]);
        }

        for (int i = 0; i < b.length; i++) {
            if (set.contains(b[i])) {
                result.add(b[i]);
            }
        }

        System.out.println("Unique Shared Codes: " + result);
    }
}