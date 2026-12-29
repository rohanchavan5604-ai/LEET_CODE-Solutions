class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();

        int left = 0, right = arr.length - 1;

        while (left < right) {
            while (left < right && !isVowel(arr[left]))
                left++;

            while (left < right && !isVowel(arr[right]))
                right--;

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }

    public boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna