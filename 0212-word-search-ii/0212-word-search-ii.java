import java.util.*;

class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    TrieNode root = new TrieNode();

    public List<String> findWords(char[][] board, String[] words) {

        List<String> result = new ArrayList<>();

        for (String word : words) {
            insert(word);
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                dfs(board, i, j, root, result);
            }
        }

        return result;
    }

    public void insert(String word) {

        TrieNode curr = root;

        for (char ch : word.toCharArray()) {

            int index = ch - 'a';

            if (curr.children[index] == null) {
                curr.children[index] = new TrieNode();
            }

            curr = curr.children[index];
        }

        curr.word = word;
    }

    public void dfs(char[][] board, int i, int j,
                    TrieNode node, List<String> result) {

        if (i < 0 || j < 0 ||
            i >= board.length || j >= board[0].length) {
            return;
        }

        char ch = board[i][j];

        if (ch == '#') {
            return;
        }

        int index = ch - 'a';

        if (node.children[index] == null) {
            return;
        }

        TrieNode curr = node.children[index];

        if (curr.word != null) {
            result.add(curr.word);
            curr.word = null;
        }

        board[i][j] = '#';

        dfs(board, i + 1, j, curr, result);
        dfs(board, i - 1, j, curr, result);
        dfs(board, i, j + 1, curr, result);
        dfs(board, i, j - 1, curr, result);

        board[i][j] = ch;

        if (isEmpty(curr)) {
            node.children[index] = null;
        }
    }

    public boolean isEmpty(TrieNode node) {

        for (TrieNode child : node.children) {
            if (child != null) {
                return false;
            }
        }

        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna