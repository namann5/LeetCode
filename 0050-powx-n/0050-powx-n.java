class Solution {
    public double myPow(double x, int n) {
        long a = n;

        if(a < 0){
            return 1.0 / power(x, -a);
        }
        return power(x,a);
       
    }

    double power(double x , long n){
        double ans =0;
         if(n==0){
            return 1;
        }
        ans = power(x, n/2);

        if(n%2 == 0){
            return ans * ans;
        }else {
            return ans * ans * x;
        }
    }
}