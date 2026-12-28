class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minSubarray = Integer.MAX_VALUE;
        int arr[] = new int[nums.length+1];
        for(int i=0; i<nums.length; i++){   // prefix array 
            arr[i+1] = nums[i] + arr[i];
        }
        int r = 1;
        int i = 0;
        if(arr[0] == target) return 1;
        while(r<=nums.length){
            if(arr[r] - arr[i] >= target){
                minSubarray = Math.min(minSubarray,r-i);
                i++;
            }
            else{
                r++;
            }
        }
        return minSubarray == Integer.MAX_VALUE ? 0 : minSubarray;
    }
}