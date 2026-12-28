class Solution {
    public boolean lemonadeChange(int[] bills) {

          
          int five = 0 ;
          int ten = 0 ;

        for (int i = 0; i < bills.length; i++) {

            int no = bills[i];

            if (no == 5) {
               five++ ;
            }

            else if (no == 10) {

                if (five > 0) {
                    ten++;
                    five--;
                }

                else {
                    return false;
                }
            }

            else if (no == 20) {

                if (ten > 0 && five > 0) {
                   ten-- ;
                   five-- ;
                }

                else if ( five >= 3) {
                    five =  five - 3;
                }

                else {
                    return false;
                }
            }
        }

        return true;
    }
}