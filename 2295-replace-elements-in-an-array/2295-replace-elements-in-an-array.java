class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int i=0;  i<nums.length; i++){
            map.put(nums[i] , i);
        }

        // process all operations
        for(int[] operation : operations){
            int oldVal = operation[0];

            int newVal = operation[1];

            // find the idx of old value
            int  idx = map.get(oldVal);

            // replace oldval with newval
            nums[idx] = newVal;

            // update map
            map.remove(oldVal);
            map.put(newVal, idx);
        }

        return nums;
    }
}