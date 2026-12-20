import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] <= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (right - mid);
                totalSum += nums[mid] * count;
            }
            stack.push(right);
        }

        stack.clear();
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] >= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (right - mid);
                totalSum -= nums[mid] * count;
            }
            stack.push(right);
        }

        return totalSum;
    }
}
