class Solution {
    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) return new ArrayList<String>();

        List<String> retList = new ArrayList<>();
        Map<String, List<String>> charMap = new HashMap<>();
        charMap.put("2", new ArrayList<>(Arrays.asList("a", "b", "c")));
        charMap.put("3", new ArrayList<>(Arrays.asList("d", "e", "f")));
        charMap.put("4", new ArrayList<>(Arrays.asList("g", "h", "i")));
        charMap.put("5", new ArrayList<>(Arrays.asList("j", "k", "l")));
        charMap.put("6", new ArrayList<>(Arrays.asList("m", "n", "o")));
        charMap.put("7", new ArrayList<>(Arrays.asList("p", "q", "r", "s")));
        charMap.put("8", new ArrayList<>(Arrays.asList("t", "u", "v")));
        charMap.put("9", new ArrayList<>(Arrays.asList("w", "x", "y", "z")));

        backtrack(digits + " ", retList, "", 0, charMap);
        return retList;
    }

    public void backtrack(String digits, List<String> retList, String curr, int idx, Map<String, List<String>> charMap) {
        if (idx == digits.length() - 1) {
            retList.add(curr);
            return;
        }

        List<String> charList = charMap.get(digits.substring(idx, idx + 1));
        for (String charac : charList) {
            backtrack(digits, retList, curr + charac, idx + 1, charMap);
        }
    }
}
