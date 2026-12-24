class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // features: we need the number with count stored alongside 
        // sorted by count
        // should be able to update the count easily 
        java.util.HashMap<Integer, Integer> frequencies = new java.util.HashMap<>(); 
        java.util.TreeMap<Integer, Set<Integer>> counts = new java.util.TreeMap<>(java.util.Comparator.reverseOrder());
        Set<Integer> newSet = new HashSet<>();  
        counts.put(1, newSet); 

        for(int num : nums){ 
            if(!frequencies.containsKey(num)){
                frequencies.put(num, 1); 
                counts.get(1).add(num); 
            }
            else{
                //already contained
                int oldfreq = frequencies.get(num); 
                frequencies.put(num, oldfreq + 1); 
                counts.get(oldfreq).remove(num); 
                if(counts.containsKey(oldfreq + 1)){
                    counts.get(oldfreq + 1).add(num); 
                }
                else{
                    Set<Integer> ns = new HashSet<>();  
                    ns.add(num); 
                    counts.put(oldfreq + 1, ns); 

                }
            }

        }

        int[] ans = new int[k]; 
        int idx = 0; 
        while(idx < k){
            Set<Integer> ns = counts.pollFirstEntry().getValue(); 
            for(int num : ns){
                ans[idx] = num; 
                idx += 1; 
                if(idx >= k){
                    return ans; 
                }
            }
        }

        return ans; 

        
    }
}
