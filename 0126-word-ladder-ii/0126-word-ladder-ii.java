class Solution {

    Map<String, List<String>> map = new HashMap<>();
    List<List<String>> result = new ArrayList<>();
    List<String> path = new ArrayList<>();

    public List<List<String>> findLadders(
        String beginWord, String endWord, List<String> wordList) {

        Set<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord))
            return result;

        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        q.add(beginWord);
        visited.add(beginWord);

        boolean found = false;

        while (!q.isEmpty() && !found) {

            int size = q.size();
            Set<String> level = new HashSet<>();

            for (int j = 0; j < size; j++) {

                String word = q.poll();
                char[] arr = word.toCharArray();

                for (int i = 0; i < arr.length; i++) {

                    char original = arr[i];

                    for (char c = 'a'; c <= 'z'; c++) {

                        arr[i] = c;
                        String next = new String(arr);

                        if (set.contains(next) && !visited.contains(next)) {

                            map.computeIfAbsent(next, k -> new ArrayList<>()).add(word);

                            if (level.add(next))
                                q.add(next);

                            if (next.equals(endWord))
                                found = true;
                        }
                    }

                    arr[i] = original;
                }
            }

            visited.addAll(level);
        }

        if (found) {
            path.add(endWord);
            dfs(endWord, beginWord);
        }

        return result;
    }

    void dfs(String word, String beginWord) {

        if (word.equals(beginWord)) {
            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);
            result.add(temp);
            return;
        }

        for (String parent : map.get(word)) {

            path.add(parent);
            dfs(parent, beginWord);
            path.remove(path.size() - 1);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna