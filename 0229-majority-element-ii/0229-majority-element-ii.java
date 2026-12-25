class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int elem1 = 0;
        int counter1 = 0;
        int elem2 = 0;
        int counter2 = 0;
        int n = nums.length;

        for( int num : nums){
            if( counter1 == 0 && num != elem2){
                elem1 = num;
                counter1 = 1;
            }else if( counter2 == 0 && num != elem1){
                elem2 = num;
                counter2 = 1;
            }else if( num == elem1){
                counter1++;
            }else if( num == elem2){
                counter2++;
            }else{
                counter1--;
                counter2--;
            }
        }

        List<Integer> ans = new ArrayList<>();
        counter1 = 0;
        counter2 = 0;
        for( int num : nums){
            if ( num == elem1) counter1++;
            else if( num == elem2) counter2++;
        }

        if( counter1 > n/3) ans.add(elem1);
        if( counter2 > n/3) ans.add(elem2);

        return ans;
    }
}