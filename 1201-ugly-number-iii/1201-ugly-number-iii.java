class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long l = 1, h = 2_000_000_000L;

        while (l < h) {
            long m = l + (h - l) / 2;

            long count = m / a + m / b + m / c
                       - m / ab - m / bc - m / ac
                       + m / abc;

            if (count >= n)
                h = m;
            else
                l = m + 1;
        }

        return (int) l;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}