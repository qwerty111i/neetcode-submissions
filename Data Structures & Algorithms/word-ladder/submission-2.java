class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) {
            return 0;
        }

        Set<String> dictionary = new HashSet<>();
        for (String word : wordList) {
            dictionary.add(word);
        }

        Deque<String> queue = new ArrayDeque<>();
        queue.add(beginWord);

        int numWords = 1;
        int queueLength = queue.size();
        while (!queue.isEmpty()) {
            if (queueLength == 0) {
                numWords++;
                queueLength = queue.size();
            }

            String currWord = queue.poll();
            queueLength--;
            for (int i = 0; i < currWord.length(); i++) {
                for (int c = 0; c < 26; c++) {
                    char[] chars = currWord.toCharArray();
                    chars[i] = (char) ('a' + c);
                    String newWord = new String(chars);

                    if (newWord.equals(endWord)) return numWords + 1;

                    if (dictionary.contains(newWord)) {
                        queue.offer(newWord);
                        dictionary.remove(newWord);
                    }
                }
            }
        }

        return 0;
    }
}
