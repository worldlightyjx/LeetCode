class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        String[] MAPPING = new String[] { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
        int n = digits.length();
        char[] path = new char[n];
        dfs(0, ans, path, digits, MAPPING);
        return ans;
    }

    private void dfs(int index, List<String> ans, char[] path, String digits, String[] MAPPING) {
        if (index == digits.length()) {
            ans.add(new String(path));
            return;
        }

        String letters = MAPPING[digits.charAt(index) - '0'];
        for (char c : letters.toCharArray()) {
            path[index] = c;
            dfs(index + 1, ans, path, digits, MAPPING);
        }
    }
}