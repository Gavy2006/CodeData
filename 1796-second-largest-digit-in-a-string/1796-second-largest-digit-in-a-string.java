class Solution {
    public int secondHighest(String s) {
        
        int firstmax = Integer.MIN_VALUE  ;
        int secondmax = Integer.MIN_VALUE ;

        for(int i = 0 ; i<s.length() ; i++){

             
            char ch = s.charAt(i) ;

if(Character.isDigit(ch)){

    int no = ch - '0' ; 

            if(no > firstmax){
                secondmax = firstmax ;
                firstmax = no ;
            }
            
            else if (no < firstmax && no > secondmax) {
    secondmax = no;
}
            }
        }


        return secondmax == Integer.MIN_VALUE ? -1 : secondmax ;
    }
}