class Solution {




    long gcd(long a, long b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }




    long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
    long count(long x, long a, long b, long c) {




        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);

        long abc = lcm(ab, c);

        return x / a + x / b + x / c
             - x / ab - x / bc - x / ac
             + x / abc;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2000000000L;



        while (low < high) {
            long mid = low + (high - low) / 2;
            long total = count(mid, a, b, c);



            if (total >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }
}
