class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        int MaxEle = Integer.MIN_VALUE;
        int secondMaxEle = Integer.MIN_VALUE;

        for(int i=0; i<n; i++){
            if(Math.abs(nums[i]) > MaxEle){
                secondMaxEle = MaxEle;
                MaxEle = Math.abs(nums[i]);

            }else if(Math.abs(nums[i]) > secondMaxEle){
                secondMaxEle = Math.abs(nums[i]);

            }
        }

        long  max = 1L * MaxEle * secondMaxEle * 100000;

        return max;


       
        
    }
}