class Solution {
    public boolean inc(int nums[]){
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]>=nums[i+1]){
                return false;
            }
        }
        return true;
    }
    public int minOperations(int[] nums) {
        int operations = 0;
            for(int i=0;i<nums.length-1;i++){
                if(nums[i]>=nums[i+1]){
                    operations += (nums[i]+1) - nums[i+1];
                    nums[i+1] = nums[i]+1;    
                }
            }
            for(int i=0;i<nums.length;i++){
                System.out.println(nums[i]);
            }

        return operations;
    }
}