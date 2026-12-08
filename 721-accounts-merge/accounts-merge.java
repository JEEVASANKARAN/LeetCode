
class Solution {

    private int[] parent;
    private int[] size;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (size[px] < size[py]) {
            int temp = px;
            px = py;
            py = temp;
        }

        parent[py] = px;
        size[px] += size[py];
    }

    public List<List<String>> accountsMerge(
            List<List<String>> accounts) {

        // Step 1: Assign an integer ID to every unique email
        Map<String, Integer> emailToId = new HashMap<>();
        Map<String, String> emailToName = new HashMap<>();

        int id = 0;

        for (List<String> account : accounts) {
            String name = account.get(0);

            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);

                if (!emailToId.containsKey(email)) {
                    emailToId.put(email, id++);
                }

                emailToName.put(email, name);
            }
        }

        // Step 2: Initialize DSU arrays
        parent = new int[id];
        size = new int[id];

        for (int i = 0; i < id; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Step 3: Union all emails belonging to the same account
        for (List<String> account : accounts) {
            int firstEmail = emailToId.get(account.get(1));

            for (int i = 2; i < account.size(); i++) {
                int currentEmail = emailToId.get(account.get(i));
                union(firstEmail, currentEmail);
            }
        }

        // Step 4: Group emails by DSU root
        Map<Integer, List<String>> groups = new HashMap<>();

        for (String email : emailToId.keySet()) {
            int emailId = emailToId.get(email);
            int root = find(emailId);

            groups.computeIfAbsent(root, k -> new ArrayList<>())
                  .add(email);
        }

        // Step 5: Sort each group and construct the answer
        List<List<String>> result = new ArrayList<>();

        for (List<String> emails : groups.values()) {
            Collections.sort(emails);

            List<String> mergedAccount = new ArrayList<>();
            mergedAccount.add(emailToName.get(emails.get(0)));
            mergedAccount.addAll(emails);

            result.add(mergedAccount);
        }

        return result;
    }
}
