class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        dfs(0, ans, path, nums);
        return ans;
    }

    private void dfs(int i, List<List<Integer>> ans, List<Integer> path, int[] nums) {
        ans.add(new ArrayList(path));

        for (int j = i; j < nums.length; j++) {
            path.add(nums[j]);
            dfs(j + 1, ans, path, nums);
            path.removeLast();
        }
    }
}