class Solution {
    public String removeOuterParentheses(String s) {
        
        StringBuilder s1 = new StringBuilder("") ;
        int count = 0  ;
          
        int i = 0 ;

        while(i<s.length()){
        
             char ch = s.charAt(i);

             if(ch == '('){

                if(count > 0){
                    s1.append('(');
                }
               count++;

             }

             else if( ch == ')'){

                if(count > 1){
                s1.append(')');
                }

                count-- ;
             }
            i++ ;
        }  

        return s1.toString() ;
    }
}