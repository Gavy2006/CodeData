class Solution {
    public int secondHighest(String s) {
        
        int first = Integer.MIN_VALUE ;
        int second = Integer.MIN_VALUE ;

        for(int i = 0 ; i<s.length() ; i++){

              char ch = s.charAt(i) ;

              if(Character.isDigit(ch)){

                int no = ch -'0' ;

                if(no > first){
                    second = first ;
                    first = no ;
                }

                else if(no < first && no > second){
                    second = no ;
                }
              }
        }

             return second == first || second == Integer.MIN_VALUE ? -1 : second ;
    }
}