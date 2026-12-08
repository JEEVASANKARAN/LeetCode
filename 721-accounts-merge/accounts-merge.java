
class Solution {

    Map<String, String> parent = new HashMap<>();
    Map<String, Integer> size = new HashMap<>();

    String find(String x) {
        if (!parent.get(x).equals(x)) {
            parent.put(x, find(parent.get(x)));
        }
        return parent.get(x);
    }

    void union(String x, String y) {

        String px = find(x);
        String py = find(y);

        if (px.equals(py)) return;

        if (size.get(px) < size.get(py)) {
            String temp = px;
            px = py;
            py = temp;
        }

        parent.put(py, px);
        size.put(px, size.get(px) + size.get(py));
    }

    public List<List<String>> accountsMerge(
        List<List<String>> accounts) {

        Map<String, String> emailToName = new HashMap<>();

        // 1. Initialize email nodes and connect emails
        for (List<String> acc : accounts) {

            String name = acc.get(0);
            String firstEmail = acc.get(1);

            for (int i = 1; i < acc.size(); i++) {

                String email = acc.get(i);

                parent.putIfAbsent(email, email);
                size.putIfAbsent(email, 1);

                emailToName.put(email, name);

                union(firstEmail, email);
            }
        }

        // 2. Group emails by their DSU root
        Map<String, List<String>> groups = new HashMap<>();

        for (String email : parent.keySet()) {

            String root = find(email);

            groups.computeIfAbsent(
                root, k -> new ArrayList<>()
            ).add(email);
        }

        // 3. Sort emails and construct answer
        List<List<String>> result = new ArrayList<>();

        for (List<String> emails : groups.values()) {

            Collections.sort(emails);

            List<String> account = new ArrayList<>();

            account.add(emailToName.get(emails.get(0)));
            account.addAll(emails);

            result.add(account);
        }

        return result;
    }
}
