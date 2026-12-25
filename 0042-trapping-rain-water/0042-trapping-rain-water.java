class Solution {
    public int trap(int[] arr) {
        int ans = 0;
        int n = arr.length;

        if( n < 3){
            return 0;
        }

        int left[] = new int[n];
        int right[] = new int[n];

        left[0] = arr[0];
        right[n-1] = arr[n-1];

        for(int i = 1 ; i < n ; i++){
            if( arr[i] > left[i-1]){
                left[i] = arr[i];
            }else{
                left[i] = left[i-1];
            }

            if( arr[n-1-i] > right[n-i]){
                right[n-1-i] = arr[n-1-i];
            }else{
                right[n-1-i] = right[n-i];
            }
        }

        for(int i = 0;  i < n ; i++){
            ans += Math.min( left[i], right[i]) - arr[i];
        }

        return ans;
    }
}