class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a,B = b,C =c;
        long ab = lcm(A,B);
        long bc = lcm(B,C);
        long ac = lcm(A,C);
        long abc = lcm(ab,c);
        long low = 1,high = 2000000000L;
        while(low<high){
            long mid = low +(high-low)/2;
            long count = mid/A + mid/B + mid/C - mid/ab - mid/bc - mid/ac + mid/abc;
            if(count>=n){
                high = mid;
            }
            else{
                low = mid+1;
            }
        }
        return (int)low;
    }
    private long gcd (long a,long b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
    private long lcm(long a,long b){
        return a/gcd(a,b)*b;
    }
}
