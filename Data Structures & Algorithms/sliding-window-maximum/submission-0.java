class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (nums == null || k <= 0) {
            return new int[0];
        }
        
        int n = nums.length;
        int[] result = new int[n - k + 1];
        int ri = 0; // result index
        
        // Deque will store indices, not values
        Deque<Integer> deque = new ArrayDeque<>();
        
        for (int i = 0; i < n; i++) {
            // 1. Remove elements out of the current window from the front
            // If the index at the front is too far to the left (i - k), remove it
            while (!deque.isEmpty() && deque.peek() < i - k + 1) {
                deque.poll();
            }
            
            // 2. Maintain the Monotonically Decreasing Order
            // Remove elements from the back that are smaller than the current element
            // because they can no longer be the maximum.
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            
            // 3. Add the current element's index
            deque.offer(i);
            
            // 4. Add the maximum (front of deque) to result
            // Only start adding to result once the first window is fully formed
            if (i >= k - 1) {
                result[ri++] = nums[deque.peek()];
            }
        }
        
        return result;
    }
}