class Solution {
    public int findContentChildren(int[] Student, int[] Cookie) {
        Arrays.sort(Student);
        Arrays.sort(Cookie);

        int i = 0 ;
        int j = 0;
        
        while( i < Student.length && j < Cookie.length ){
            if( Cookie[j] < Student[i]){
                j++;
            }else{
                j++;
                i++;
            }
        }

        return i;
    }
}