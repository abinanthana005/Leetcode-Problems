class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int[] sum = new int[1001];
        int count = 0;
        for (int[] pair : nums1) {
            if (sum[pair[0]] == 0) count++;
            sum[pair[0]] += pair[1];
        }
        for (int[] pair : nums2) {
            if (sum[pair[0]] == 0) count++;
            sum[pair[0]] += pair[1];
        }
        int[][] result = new int[count][2];
        int index = 0;
        for (int id = 1; id <= 1000; id++) {
            if (sum[id] > 0) {
                result[index++] = new int[]{id, sum[id]};
            }
        }
        return result;
    }
}
