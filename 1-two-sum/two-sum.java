class Solution {
    public int[] twoSum(int[] nums, int target) {
    int k = nums.length;
    for(int i = 0 ; i < k - 1 ; i++){
        for(int j = i+1 ; j < k ; j++){
            if (nums[i] + nums[j] == target){
                return new int []{i , j};
            }

        } 
    }
    return new int []{};
    }
}