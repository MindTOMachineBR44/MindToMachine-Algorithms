class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] lastSeen = new int[128];   // lastSeen[c] = (c ka last index) + 1, default 0 = "kabhi nahi dekha"
        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            left = Math.max(left, lastSeen[c]);   // window kabhi peeche nahi jayegi
            lastSeen[c] = right + 1;              // next time left yahin se start hoga

            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}