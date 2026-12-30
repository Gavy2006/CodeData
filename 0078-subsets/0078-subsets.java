class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        
        List<List<Integer>> listb  = new ArrayList<>() ;
        List<Integer> list = new ArrayList<>() ;

        return mycode(nums , 0 ,listb , list);
    }

    public static List<List<Integer>> mycode(int[] nums , int n , List<List<Integer>> listb , List<Integer> list){
         
         if(n == nums.length){
            listb.add(new ArrayList<>(list)) ;
            return listb ;
         }

         mycode(nums , n+1 , listb ,list) ;
         list.add(nums[n]) ;
         mycode(nums , n+1 , listb ,list) ;
         list.remove(list.size() - 1);

       return listb;

    }
}