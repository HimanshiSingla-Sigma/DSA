class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
         List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);

        for( int first = 0 ; first < n-2; first++){
            if( first > 0 && nums[first] == nums[first-1]) continue;
            int second = first+1;
            int third = n-1;

            while( second < third){
                long sum = (long)nums[first] + nums[second] + nums[third];
                if( sum < 0 ){
                    second++;
                }else if( sum > 0){
                    third--;
                }else{// found the triplet
                    List<Integer> triplet = new ArrayList<>();
                    triplet.add(nums[first]);
                    triplet.add(nums[second]);
                    triplet.add(nums[third]);
                    ans.add(triplet);
                    second++;
                    third--;
                    while( second < third && nums[second] == nums[second-1]) second++;
                    while( second < third && nums[third] == nums[third+1]) third--;
                }
            }
        }

        return ans;
    }
}