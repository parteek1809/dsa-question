// class Solution {
//     public double findMaxAverage(int[] nums, int k) {
//         int n = nums.length;
//         double sum = 0;
//         for(int i=0; i<k; i++){
//             sum += nums[i];
//         }
//         double avg = sum / k;
//         double maxAverage = avg;
//         for(int i=k; i<n; i++){
//             sum -= nums[i-k];
//             sum += nums[i];
//             avg = sum / k;
//             maxAverage = Math.max(maxAverage, avg);
//         }
//         return maxAverage;
//     }
// }

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        int maxSum = sum;
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k];
            maxSum = Math.max(maxSum, sum);
        }
        return (double) maxSum / k;
    }
}