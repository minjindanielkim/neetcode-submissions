class Solution {
  public int[][] kClosest(int[][] points, int k) {
    PriorityQueue<int[]> pq = new PriorityQueue<>(
        (p1, p2) -> distance(p1) - distance(p2)
    );

    for(int[] point: points) {
      pq.offer(point);
    }

    int[][] result = new int[k][2];
    for(int i = 0; i < k; i++) {
      result[i] = pq.poll();
    }
    return result;
  }

  private int distance(int[] points) {
    return points[0]*points[0] + points[1]*points[1];
  }
}