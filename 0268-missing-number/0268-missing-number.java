class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int res = n;

        for(int i = 0 ; i < n ; i++){
            int xor =  i ^ nums[i];
            res = res ^ xor;
        }

        return res;
    }
}