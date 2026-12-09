class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        if(s.contains(sub)) return true;

        Map<Character, Set<Character>> mapLetters = new HashMap<>();

        for(char[] map : mappings){
            char old = map[0];
            char newC = map[1];

            mapLetters.computeIfAbsent(old, k -> new HashSet<>()).add(newC);
        }

        int n = s.length();
        int sn = sub.length();

        for(int i = 0; i <= n - sn; i++){
            boolean match = true;

            for(int j = 0; j < sn && match; j++){
                char mainChar = s.charAt(i + j);
                char subChar = sub.charAt(j);

                boolean straightCharMatch = (mainChar == subChar);
                boolean replaceCharMatch = mapLetters.getOrDefault(subChar, Collections.emptySet()).contains(mainChar);

                if(!straightCharMatch && !replaceCharMatch) match = false;
            }

            if(match) return true;
        }

        return false;
    }
}