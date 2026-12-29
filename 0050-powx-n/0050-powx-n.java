class Solution {
    public double myPow(double x, int n) {

        long N = n ;

        if (N == 0)
            return 1;

        else if (N < 0) {
            N = -N ;
            return 1 /mycode( x, N);
        }

        return mycode(x, N);
    }

    public static double mycode(double x, long n) {

        if (n == 0)
            return 1;

        if (n % 2 == 0) {
            return mycode(x * x, n / 2);
        }

        return  x *  mycode(x * x , n/2);
    }
}