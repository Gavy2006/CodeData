class Solution {
    public List<String> generateParenthesis(int n) {
        
        List<String> list = new ArrayList<>() ;
        StringBuilder s = new StringBuilder() ;
        return mycode(n , n , s , list) ;
    }

    public List<String> mycode(int right , int left , StringBuilder s , List<String> list ){
            
            if(right == 0 && left == 0 ){
                list.add(s.toString()) ;
                return list ;
            }

            if(right >= left && right > 0){
              s.append("(") ;     
              mycode(right-1 , left , s , list ) ;
              s.deleteCharAt(s.length()-1);
            }

            else{
              if(right > 0){s.append("(") ;     
              mycode(right-1 , left , s , list) ;
                            s.deleteCharAt(s.length()-1);
}

             if(left > 0){ s.append(")") ;     
              mycode(right , left-1 , s , list) ;
                            s.deleteCharAt(s.length()-1);
}
            }
        

        return list ;
    }
}