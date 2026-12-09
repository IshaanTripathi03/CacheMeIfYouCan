class Solution {
    List<String> result = new ArrayList<>();
    static List<Character>[] phone = new ArrayList[10];
    void solve(int index, String digits, StringBuilder sb) {
        if (index == digits.length()) {
            result.add(sb.toString());
            return;
        }
        int digit = digits.charAt(index) - '0';
        for (char c : phone[digit]) {
            sb.append(c);
            solve(index + 1, digits, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) return result;
        char ch = 'a';
        for (int i = 2; i < 10; i++) {
            phone[i] = new ArrayList<>();
            int count = (i == 7 || i == 9) ? 4 : 3;
            for (int j = 0; j < count; j++) {
                phone[i].add(ch++);
            }
        }
        solve(0, digits, new StringBuilder());
        return result;
    }
}