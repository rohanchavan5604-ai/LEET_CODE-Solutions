class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        int[] arr = new int[26];
 
        for(int i = 0; i < magazine.length(); i++) {
            char ch = magazine.charAt(i);
            arr[ch - 'a']++;
        }
 
        for(int i = 0; i < ransomNote.length(); i++) {

            char ch = ransomNote.charAt(i);

            if(arr[ch - 'a'] == 0) {
                return false;
            }

            arr[ch - 'a']--;
        }

        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna