class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long bc = lcm(c, b);
        long ca = lcm(a, c);

        long abc = lcm(ab, c);

        long s = 1;
        long e = 2_000_000_000L;

        while(s<e){

            long mid = s + (e-s)/2;

            long count = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ca + mid/abc;

            if(count<n){
                s = mid+1;
            }else{
                e = mid;
            }

        }

        return (int)e;
        
    }

    public long lcm(long a, long b){

        return (a/gcd(a,b))*b;
    }

    public long gcd(long a, long b){
        if(b==0)
            return a;
        
        return gcd(b, a%b);
    }
}