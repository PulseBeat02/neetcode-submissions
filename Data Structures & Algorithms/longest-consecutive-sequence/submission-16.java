class Solution {
    public int longestConsecutive(int[] nums) {

        if (nums.length == 0) return 0;

        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);

        int max = 1;
        for (int num : set) {
            if (set.contains(num - 1)) continue; // sequence checked
            int len = 0;
            while (set.contains(num + len)) len++;
            max = Math.max(max, len);
        }

        return max;
    }
}
