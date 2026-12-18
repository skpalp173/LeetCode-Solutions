
import java.util.*;
import java.math.BigInteger;

class Solution {

    static class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long getValue(long x) {
            return m * x + b;
        }
    }

    
    boolean isBad(Line a, Line b, Line c) {

        BigInteger left = BigInteger.valueOf(b.b - a.b)
                .multiply(BigInteger.valueOf(b.m - c.m));

        BigInteger right = BigInteger.valueOf(c.b - b.b)
                .multiply(BigInteger.valueOf(a.m - b.m));

        return left.compareTo(right) >= 0;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;
        long INF = Long.MAX_VALUE / 4;

        long[] P = new long[n + 1];
        long[] C = new long[n + 1];

        // Prefix sums
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        Arrays.fill(prev, INF);
        prev[0] = 0;

        long ans = INF;

        
        for (int i = 1; i <= n; i++) {

            Arrays.fill(curr, INF);

            Deque<Line> dq = new ArrayDeque<>();

            for (int r = i; r <= n; r++) {

                
                int j = r - 1;

                if (prev[j] != INF) {

                    Line newLine = new Line(
                        -C[j],
                        prev[j]
                    );

                   
                    while (dq.size() >= 2) {

                        Line a = dq.peekLast();
                        Line b = dq.peekLast();

                        
                        Iterator<Line> it = dq.descendingIterator();
                        it.next();
                        b = it.next();

                        if (isBad(b, a, newLine)) {
                            dq.removeLast();
                        } else {
                            break;
                        }
                    }

                    dq.addLast(newLine);
                }

                long x = P[r] + (long) k * i;

                
                while (dq.size() >= 2 &&
                       dq.peekFirst().getValue(x) >=
                       getSecond(dq).getValue(x)) {

                    dq.removeFirst();
                }

                if (!dq.isEmpty()) {

                    long best = dq.peekFirst().getValue(x);

                    curr[r] = x * C[r] + best;
                }
            }

            ans = Math.min(ans, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return ans;
    }

    
    Line getSecond(Deque<Line> dq) {
        Iterator<Line> it = dq.iterator();
        it.next();
        return it.next();
    }
}
