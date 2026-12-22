class Solution {
  public int characterReplacement(String s, int k) {
    Map<Character, Integer> window = new HashMap<>();
    int left = 0;
    int res = 0;
    for(int right = 0; right < s.length(); right++) {
      window.put(s.charAt(right), window.getOrDefault(s.charAt(right), 0)+1);
      while((right-left+1) - Collections.max(window.values()) > k) {
        window.put(s.charAt(left), window.get(s.charAt(left))-1);
        left++;
      }
      res = Math.max(right-left+1, res);
    }
    return res;
  }
}