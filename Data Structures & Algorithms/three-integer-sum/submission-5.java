class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Set<List<Integer>> solutions = new HashSet<>();
        for (int i = 0; i < n; i++) {
            solutions.addAll(twoSum(nums, n, i));
        }
        List<List<Integer>> ans = new ArrayList<>();
        ans.addAll(solutions);
        return ans;
    }

    public Set<List<Integer>> twoSum(int[] nums, int n, int i) {
        int target = -nums[i];
        Set<List<Integer>> ans = new HashSet<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int j = 0; j < n; j++) {
            if (j == i) continue;
            if (map.containsKey(target - nums[j])) {
                List<Integer> list = Arrays.asList(
                    target - nums[j],
                    -target,
                    nums[j]
                );
                Collections.sort(list);
                ans.add(list);
            }
            map.put(nums[j], j);
        }
        return ans;
    }
}
