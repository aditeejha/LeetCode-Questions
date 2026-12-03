class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int sum=0;
        int len=0; int minlen=Integer.MAX_VALUE;
        int i=0; int j=0;
        while(j<n || sum>=target){
            if(sum<target){
                sum+=nums[j]; j++;
            }
            else{
                minlen=Math.min(j-i, minlen);
                sum-=nums[i]; i++;
            }
        }
        return minlen==Integer.MAX_VALUE?0:minlen;
    }
}