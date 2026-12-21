class Solution {
  public boolean isAnagram(String s, String t) {
    if(s.length() != t.length()) return false; 
    Map<Character, Integer> s_char = new HashMap<>();
    Map<Character, Integer> t_char = new HashMap<>();

    for(int i = 0; i < s.length(); i++) {
      s_char.put(s.charAt(i), s_char.getOrDefault(s.charAt(i), 0)+1);
    }
    for(int j = 0; j < t.length(); j++) {
      t_char.put(t.charAt(j), t_char.getOrDefault(t.charAt(j), 0)+1);
    }

    if(s_char.equals(t_char)) {
      return true;
    }
    return false;
  } 
}