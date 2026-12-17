class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        int n = nums.length;
        int[] res = new int[n - k + 1];

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(nums[b], nums[a]));
        for (int i = 0; i < k; i++) {
            pq.add(i);
        }
        
        res[0] = nums[pq.peek()];

        for (int i = k; i < n; i++) {
            pq.add(i);

            while (!pq.isEmpty() && pq.peek() <= i - k) {
                pq.poll();
            }

            res[i - k + 1] = nums[pq.peek()];
        }

        return res;
    }
}
