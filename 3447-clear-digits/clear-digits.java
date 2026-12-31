class Solution {
    public String clearDigits(String s) {
        Deque<Character> dq = new ArrayDeque<>();

        for(char c : s.toCharArray()){
            if(Character.isLetter(c)) dq.push(c);
            else dq.pop();
        }

        StringBuilder sb = new StringBuilder();

        while(!dq.isEmpty()) sb.append(dq.pollLast());

        return sb.toString();
    }
}