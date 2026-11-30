class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<double[]> minHeap = new PriorityQueue<>((a, b) -> Double.compare(a[0], b[0]));
        for(int i = 0; i < points.length; i++){
            int x = points[i][0], y = points[i][1];
            minHeap.offer(new double[]{Math.sqrt((double)x*x + (double)y*y), (double)i});
        }
        int[][] res = new int[k][2];
        for(int i = 0; i < k; i++){
            double[] entry = minHeap.poll();
            int idx = (int)entry[1];
            res[i][0] = points[idx][0];
            res[i][1] = points[idx][1];
        }
        return res;
    }
}
