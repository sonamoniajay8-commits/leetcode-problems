class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long x = a, y = b, z = c;
        long ab = lcm(x, y);
        long bc = lcm(y, z);
        long ac = lcm(x, z);
        long abc = lcm(ab, z);

        long lo = 1, hi = 2_000_000_000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long cnt = mid / x + mid / y + mid / z
                     - mid / ab - mid / bc - mid / ac
                     + mid / abc;
            if (cnt >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    private long lcm(long p, long q) {
        return (p / gcd(p, q)) * q;
    }

    private long gcd(long p, long q) {
        while (q != 0) {
            long t = p % q;
            p = q;
            q = t;
        }
        return p;
    }
}