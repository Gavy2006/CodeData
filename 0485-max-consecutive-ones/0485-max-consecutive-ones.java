class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        
        int i = 0 ;
        int j = 0 ;
        int max = 0 ;
        
        while(j<nums.length){
        
        if (nums[j] == 1){
            max= Math.max(max , j-i+1);
            j++ ;
        }
        else{
            j++ ;
            i = j ; 
        }

        }

        return max ;
    }
}