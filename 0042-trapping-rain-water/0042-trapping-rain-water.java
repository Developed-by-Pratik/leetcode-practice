class Solution {
    public int trap(int[] heights) {
        int[] leftArr = new int[heights.length];
        leftArr[0] = heights[0];

        for (int i = 1; i < heights.length; i++) {
            leftArr[i] = Math.max(leftArr[i - 1], heights[i]);
        }

        int[] rightArr = new int[heights.length];
        rightArr[heights.length - 1] = heights[heights.length - 1];

        for (int i = heights.length - 2; i >= 0; i--) {
            rightArr[i] = Math.max(rightArr[i + 1], heights[i]);
        }

        int sum = 0;

        for (int i = 0; i < heights.length - 1; i++) {
            sum += Math.max(0, Math.min(leftArr[i], rightArr[i]) - heights[i]);
        }

        return sum;
    }
}