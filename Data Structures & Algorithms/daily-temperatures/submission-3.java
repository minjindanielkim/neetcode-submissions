class Solution {
  public int[] dailyTemperatures(int[] temperatures) {
    Deque<Integer> stack = new ArrayDeque<>(); // holds indicies 
    int[] res = new int[temperatures.length];

    for(int i = 0; i < temperatures.length; i++) {
      while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
        int j = stack.pop();
        res[j] = i - j;
      }
      stack.push(i);
    }
    return res;
  }
}