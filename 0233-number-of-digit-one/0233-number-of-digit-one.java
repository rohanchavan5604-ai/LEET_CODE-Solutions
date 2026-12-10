class Solution {
    public int countDigitOne(int n) {

        long count = 0;

        for (long factor = 1; factor <= n; factor *= 10) {

            long higher = n / (factor * 10);

            long current = (n / factor) % 10;

            long lower = n % factor;

            if (current == 0) {

                count += higher * factor;

            } 
            else if (current == 1) {

                count += higher * factor + lower + 1;

            } 
            else {

                count += (higher + 1) * factor;
            }
        }

        return (int) count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna