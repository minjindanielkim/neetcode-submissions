class Solution {
  public int lengthOfLongestSubstring (String s) {
    Set<Character> window = new HashSet<>();
    int left = 0;
    int right = 0;    
    int res = 0;

    while(right < s.length()) {
      if(!window.contains(s.charAt(right))) {
        window.add(s.charAt(right));
        right++;
      } else {
        window.remove(s.charAt(left));
        left++;
      }
      res = Math.max(right-left, res);
    }
    return res;
  }
}