class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] maps = new boolean[128][128];
        int n = s.length();
        int subn = sub.length();

        for(char[] map : mappings) maps[map[0]][map[1]]  = true;

        for(int i = 0; i <= n - subn; i++){
            boolean match = true;

            for(int j = 0; j < subn; j++){
                char from = sub.charAt(j);
                char to = s.charAt(i + j);

                if(from != to && !maps[from][to]){
                    match = false;
                    break;
                }
            }

            if(match) return true;
        }

        return false;
    }
}