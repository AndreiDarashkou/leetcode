package medium;

import java.util.PriorityQueue;

public class FindKthLargest {

    public int findKthLargest(int[] nums, int k) {
        if (k < 1 || nums.length < k) {
            throw new IllegalArgumentException();
        }

        PriorityQueue<Integer> queue = new PriorityQueue<>(k);//head is the lowest value
        for (int n : nums) {
            if (queue.size() < k) {
                queue.add(n);
            } else if (queue.peek() < n) {
                queue.remove();//remove smallest
                queue.add(n);
            }
        }
        return queue.peek();
    }
}
