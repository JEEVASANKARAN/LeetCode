class Solution {
    Map<String, String> parent = new HashMap<>();
    Map<String, Double> weight = new HashMap<>();

    String find(String x) {

        if (!parent.get(x).equals(x)) {
            String oldParent = parent.get(x);
            String root = find(oldParent);

            weight.put(x, weight.get(x) * weight.get(oldParent));
            parent.put(x, root);
        }

        return parent.get(x);
    }

    void add(String x) {
        if (parent.containsKey(x))
            return;

        parent.put(x, x);
        weight.put(x, 1.0);
    }

    void union(String x, String y, double value) {
        add(x);
        add(y);
        
        String rootX = find(x);
        String rootY = find(y);
        
        if(rootX.equals(rootY)) return;
        
        parent.put(rootX, rootY);
        weight.put(rootX, value * weight.get(y) / weight.get(x));
        
    }

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        
        for(int i = 0; i < equations.size(); i++){
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);

            union(a, b, values[i]);
        }

        int n = queries.size();
        double[] res = new double[n];

        for(int i = 0; i < n; i++){
            String a = queries.get(i).get(0);
            String b = queries.get(i).get(1);

            if(!parent.containsKey(a) || !parent.containsKey(b)){
                res[i] = -1.0;
                continue;
            }

            String rootA = find(a);
            String rootB = find(b);

            if (!rootA.equals(rootB)) res[i] = -1.0;

            else res[i] = weight.get(a) / weight.get(b);
        }

        return res;

    }
}