public class Rotatearrau {

    static void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) return;

        k = k % n;

        rotate1(0, k - 1, nums);
        rotate1(k, n - 1, nums);
        rotate1(0, n - 1, nums);
    }

    static void rotate1(int i, int j, int[] nums) {
        while (i < j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        int k = Integer.parseInt(args[0]);
        int n = args.length - 1;

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(args[i + 1]);
        }

        rotate(nums, k);

        for (int x : nums) {
            System.out.print(x + " ");
        }
    }
}