class Solution {
  public List<List<String>> groupAnagrams(String[] strs) {
    Map<String, List<String>> groups = new HashMap<>();
    for(String word : strs) {
      int[] count = new int[26];
      for(char c : word.toCharArray()) {
        count[c - 'a']++;
      }
      String key = Arrays.toString(count);
      if(!groups.containsKey(key)) {
        groups.put(key, new ArrayList<>());
      }
      groups.get(key).add(word);
    }
    return new ArrayList<>(groups.values());
  }
}
