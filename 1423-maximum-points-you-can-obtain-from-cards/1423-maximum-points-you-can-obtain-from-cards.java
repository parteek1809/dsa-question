class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        int n = cardPoints.length;
        for(int i=0;i<cardPoints.length;i++){
            sum += cardPoints[i];
        }
        if(k==cardPoints.length) return sum;

        int window = n - k;
        int windowSum = 0;
        for(int i=0;i<window;i++){
            windowSum += cardPoints[i];
        }
        int minWindowSum = windowSum;
        for(int i=window; i<cardPoints.length; i++){
            windowSum += cardPoints[i] - cardPoints[i-window];
            minWindowSum = Math.min(windowSum , minWindowSum);
        }
        return sum - minWindowSum;
    }
}