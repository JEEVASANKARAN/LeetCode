class Solution {
    Map<String, String> parent =  new HashMap<>();
    Map<String, Integer> size = new HashMap<>();

    String find(String x){
        if(!parent.get(x).equals(x)) parent.put(x, find(parent.get(x)));

        return parent.get(x);
    }

    void union(String x, String y){

        x = find(x);
        y = find(y);

        if(x.equals(y)) return;

        if(size.get(y) > size.get(x)){
            String temp = x;
            x = y;
            x = temp;
        }
        parent.put(y, x);
        size.put(x, size.get(x) + size.get(y));

    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, String> email_name = new HashMap<>();

        for(List<String> acc : accounts){
            String name = acc.get(0);
            String fEmail = acc.get(1);

            for(int i = 1; i < acc.size(); i++){
                String email = acc.get(i);

                email_name.put(email, name);

                parent.putIfAbsent(email, email);
                size.putIfAbsent(email, 1);

                union(fEmail, email);
            }
        }

        Map<String, List<String>> group = new HashMap<>();

        for(String key : parent.keySet()){

            String root = find(key);
            group.computeIfAbsent(root, k -> new ArrayList<>()).add(key);

        }

        List<List<String>> res = new ArrayList<>();

        for(List<String> grp : group.values()){

            String name = email_name.get(grp.get(0));
            Collections.sort(grp);
            List<String> acc = new ArrayList<>();
            acc.add(name);
            acc.addAll(grp);
            res.add(acc);
        }

        return res;
    }
}