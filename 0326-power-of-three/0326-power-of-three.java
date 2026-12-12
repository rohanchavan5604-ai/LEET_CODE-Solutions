class Solution {
    public boolean isPowerOfThree(int n) {
        while(n>=3){
            if(n%3!=0) return false;
            n=n/3;
        }
        return n==1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna