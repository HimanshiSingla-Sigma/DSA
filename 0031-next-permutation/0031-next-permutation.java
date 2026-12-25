class Solution {
    public void reverse(int[] nums, int start , int end){
        for( int i = start , j = end ; i <= j; i++, j--){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

    public void nextPermutation(int[] nums) {
        // Your code goes here
        int idx = -1;
        int n = nums.length;

        for( int i = n-2 ; i>= 0 ; i--){
            if( nums[i] < nums[i+1]){
                idx = i;
                break;
            }
        }
        if( idx == -1){
            reverse(nums, 0,n-1);
            return;
        }

        for( int i = n-1; i >= idx+1 ; i--){
            if( nums[i] > nums[idx]){
                // nums[i] and nums[idx]
                int temp = nums[i];
                nums[i] = nums[idx];
                nums[idx] = temp;
                break;
            }
        }

        // reverse the array from idx+1 to end
        reverse(nums, idx+1, n-1);

    }
}