
class Solution {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 6);

        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses ||
                (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            for (int i = 0; i < n; i++) {

                int bulb = 1;

               
                if ((mask & 1) != 0)
                    bulb ^= 1;

                // Button 2: Even positions
                if ((mask & 2) != 0 && (i + 1) % 2 == 0)
                    bulb ^= 1;

                // Button 3: Odd positions
                if ((mask & 4) != 0 && (i + 1) % 2 == 1)
                    bulb ^= 1;

                // Button 4: 1, 4, 7, 10...
                if ((mask & 8) != 0 && i % 3 == 0)
                    bulb ^= 1;

                if (bulb == 1)
                    state |= (1 << i);
            }

            set.add(state);
        }

        return set.size();
    }
}
