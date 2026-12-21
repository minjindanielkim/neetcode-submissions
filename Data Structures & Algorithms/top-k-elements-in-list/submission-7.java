class Solution {
  public int[] topKFrequent(int[] nums, int k) {
    Map<Integer, Integer> freq = new HashMap<>();
    for(int num: nums) {
      freq.put(num, freq.getOrDefault(num, 0)+1);
    }
    List<Integer>[] buckets = new List[nums.length + 1];
    for(Map.Entry<Integer, Integer> e : freq.entrySet()) {
      int num = e.getKey();
      int count = e.getValue();
      if(buckets[count] == null) {
        buckets[count] = new ArrayList<>();
      }
      buckets[count].add(num);
    }
    int[] result = new int[k];
    int idx = 0;

    for(int i = buckets.length - 1; i >= 0; i--) {
      if(buckets[i] == null) continue;

      for(int n : buckets[i]) {
        result[idx] = n;
        idx++;
        if(idx == k) return result;
      }
    }
    return result;
  }
}