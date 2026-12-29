class Solution {
    public int removeDuplicates(int[] nums) {

      int i = 0 ; 
      int count = 1 ;

      for(int j = 1 ; j<nums.length ; j++){
            
            if(nums[j] != nums[i]){
                count++ ;
                i = j ;
                nums[count-1] = nums[j] ;
            }
      }

      return count ;
    }
}