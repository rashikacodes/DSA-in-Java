import java.util.*;

class Solution {
    public int ladderLength(String startWord, String targetWord, List<String> wordList) {
        Queue<AbstractMap.SimpleEntry<String, Integer>> q = new LinkedList<>();
        q.add(new AbstractMap.SimpleEntry<>(startWord, 1));
        Set<String> st = new HashSet<>(wordList);
        if (!st.contains(targetWord)) return 0;
        st.remove(startWord);
        while (!q.isEmpty()) {
            String word = q.peek().getKey();
            int steps = q.peek().getValue();
            q.poll();
            if (word.equals(targetWord))
                return steps;
            char[] wordArr = word.toCharArray();
            for (int i = 0; i < wordArr.length; i++) {
                char original = wordArr[i];
                for (char ch = 'a'; ch <= 'z'; ch++) {
                    wordArr[i] = ch;
                    String newWord = new String(wordArr);
                    if (st.contains(newWord)) {
                        st.remove(newWord);
                        q.add(new AbstractMap.SimpleEntry<>(newWord, steps + 1));
                    }
                }
                wordArr[i] = original;
            }
        }
        return 0;
    }
}
