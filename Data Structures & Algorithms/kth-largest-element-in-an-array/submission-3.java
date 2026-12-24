class Solution {
    public int findKthLargest(int[] nums, int k) {
        // 1. Create a Min-Heap PriorityQueue
        // In Java, PriorityQueue is a Min-Heap by default.
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // 2. Iterate through the array
        for (int num : nums) {
            minHeap.offer(num); // Add element to the heap

            // 3. Maintain the heap size at most k
            if (minHeap.size() > k) {
                // If the heap grows larger than k, remove the smallest element (root).
                // We are effectively keeping the k LARGEST elements.
                minHeap.poll(); 
            }
        }

        // 4. The root of the Min-Heap is the Kth largest element
        return minHeap.peek();
    }
}
