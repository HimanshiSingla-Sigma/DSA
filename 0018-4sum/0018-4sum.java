class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        HashSet<List<Integer>> set = new HashSet<>();
        int n = nums.length;
        Arrays.sort(nums);

        for( int first = 0 ; first < n-3 ; first++){
            if( first > 0 && nums[first] == nums[first-1] ) continue;
            for( int second = first+1 ; second < n-2 ; second++){
                if( second != first+1 && nums[second] == nums[second-1]) continue;
                int third = second+1;
                int forth = n-1;
                while( third < forth){
                    long sum = (long) nums[first] + nums[second] + nums[third] + nums[forth];
                    if( sum == target){
                        List<Integer> quadruplet = new ArrayList<>();
                        quadruplet.add(nums[first]);
                        quadruplet.add(nums[second]);
                        quadruplet.add(nums[third]);
                        quadruplet.add(nums[forth]);
                        set.add(quadruplet);
                        third++;
                        forth--;
                        while( third < forth && nums[third] == nums[third-1]) third++;
                        while( third < forth && nums[forth] == nums[forth+1]) forth--;
                    }else if( sum > target){
                        forth--;
                    }else{// sum < target
                        third++;
                    }
                }
            }
        }

        List<List<Integer>> ans = new ArrayList<>();
        for(List<Integer> quad : set){
            ans.add(quad);
        }

        return ans;
    }
}