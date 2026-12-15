
class Solution {
    public int countGoodNumbers(long n) {

        long mod = 1000000007;

        long a = n / 2;
        long b = n - a;

        long ans1 = 1;
        long ans2 = 1;

        long x = 4;
        long y = 5;

        while (a != 0) {
            if (a % 2 == 0) {
                x = (x * x) % mod;
                a /= 2;
            }
            else {
                ans1 = (ans1 * x) % mod;
                a--;
            }
        }

        while (b != 0) {
            if (b % 2 == 0) {
                y = (y * y) % mod;
                b /= 2;
            }
            else {
                ans2 = (ans2 * y) % mod;
                b--;
            }
        }

        return (int)((ans1 * ans2) % mod);
    }
}
