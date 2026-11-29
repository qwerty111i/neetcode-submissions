class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> bracketMap = new HashMap<>();
        bracketMap.put(')', '(');
        bracketMap.put('}', '{');
        bracketMap.put(']', '[');

        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!bracketMap.containsKey(c)) {
                stack.push(c);
            } else {
                if (stack.size() == 0) return false;
                char openBracket = bracketMap.get(c);
                char currBracket = stack.poll();

                if (openBracket != currBracket) return false;
            }
        }

        if (stack.size() == 0) return true;
        return false;
    }
}
