import java.util.ArrayList;
import java.util.Arrays;

class GFG {
    public static ArrayList<Integer> sumClosest(int[] arr, int target)
    {
        Arrays.sort(arr);
        int n = arr.length;
        ArrayList<Integer> res = new ArrayList<>();
        int minDiff = Integer.MAX_VALUE;

        int left = 0, right = n - 1;

        while (left < right) {
            int currSum = arr[left] + arr[right];

            // Check if this pair is closer than the closest
            // pair so far
            if (Math.abs(target - currSum) < minDiff) {
                minDiff = Math.abs(target - currSum);
                res.clear();
                res.add(arr[left]);
                res.add(arr[right]);
            }

            // If this pair has less sum, move to greater
            // values
            if (currSum < target)
                left++;

            // If this pair has more sum, move to smaller
            // values
            else if (currSum > target)
                right--;

            // If this pair has sum = target, return it
            else
                return res;
        }

        return res;
    }

    public static void main(String[] args)
    {
        int[] arr = { 5, 2, 7, 1, 4 };
        int target = 10;

        ArrayList<Integer> ans = sumClosest(arr, target);

        if (ans.isEmpty()) {
            System.out.println("[]");
        }
        else {
            System.out.println("[" + ans.get(0) + ", "
                               + ans.get(1) + "]");
        }
    }
}