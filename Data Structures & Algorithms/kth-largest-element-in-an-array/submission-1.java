class Solution {
    public int findKthLargest(int[] nums, int k) {
        // keep a min heap of size k and then pop off the top at the end 

        // min heap initialization 
        java.util.PriorityQueue<Integer> minHeap = new java.util.PriorityQueue<>(); 

        for(int num : nums){ 
            minHeap.add(num); 
            if(minHeap.size() > k){
                minHeap.poll(); 
            }
        }

        return (minHeap.poll()); 
    }
}