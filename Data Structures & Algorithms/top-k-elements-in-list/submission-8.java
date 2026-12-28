class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // [1, 2, 2, 3, 3, 3]
        Map<Integer, Integer> freqs = new HashMap<>();
        for (int num : nums) 
            freqs.put(num, freqs.getOrDefault(num, 0) + 1);
        
        List<Integer>[] freq = new List[nums.length + 1];
        for (int i = 0; i < freq.length; i++) {
            freq[i] = new ArrayList<>();
        }

        for (Map.Entry<Integer, Integer> entry : freqs.entrySet()) {
            freq[entry.getValue()].add(entry.getKey());
        }

        int[] ans = new int[k];
        int l = 0;
        for (int i = freq.length - 1; i >= 0; i--) {
            List<Integer> list = freq[i];
            for (int num : list) {
                ans[l] = num;
                l++;
                if (l == ans.length) return ans;
            }
        }

        return ans;

    }
}
