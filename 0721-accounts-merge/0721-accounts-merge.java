class Solution {
    class DSU{
        int[]parent;
        int []size;
        DSU(int n){
            parent = new int[n];
            size = new int[n];
            for(int i=0;i<n;i++){
                parent[i]=i;
                size[i]=1;

            }
        }

        
        int findPar(int x){
            if(parent[x]==x){
                return x;
            }
            return findPar(parent[x]);
        }

        void unionBySize(int u ,int v){
            int parU = findPar(u);
            int parV = findPar(v);
            if(parU==parV)return;

            else if (size[u]<=size[v]){
                parent[parU]=parV;
                size[parV]+=size[parU];
            }else{
                parent[parV]=parU;
                size[parU]+=size[parV];
            }

        }


    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DSU dsu = new DSU(n);
        Map<String,Integer> emailToAccount = new HashMap<>();
        for(int i=0;i<n;i++){
            for(int j=1;j<accounts.get(i).size();j++){
                String email = accounts.get(i).get(j);
                if(!emailToAccount.containsKey(email)){
                    emailToAccount.put(email,i);
                }
                dsu.unionBySize(i, emailToAccount.get(email));
            }
        }

        Map<Integer,List<String>> mergedEmails = new HashMap<>();
        for(String email : emailToAccount.keySet()){
            int root = dsu.findPar(emailToAccount.get(email));
            mergedEmails.computeIfAbsent(root,k->new ArrayList<>()).add(email);
        }
        List<List<String>> results = new ArrayList<>();
        for(int root : mergedEmails.keySet()){
            List<String> emails = mergedEmails.get(root);
            Collections.sort(emails);
            List<String> account = new ArrayList<>();
            account.add(accounts.get(root).get(0));
            account.addAll(emails);
            results.add(account);
        }

        return results;

        
    }
}