class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();
        int[]first = new int[26];
        int[]last = new int[26];
        Arrays.fill(first,-1);
        for(int i=0;i<n;i++){
            int c = s.charAt(i)-'a';
            if(first[c]==-1){
                first[c]=i;
            }
            last[c]=i;

        }
        ArrayList<int[]>intervals= new ArrayList<>();
        for(int i=0;i<26;i++){
            if(first[i]==-1){
                continue;
            }
            int start = first[i];
            int end = last[i];
            boolean valid = true;
            for(int c=start;c<=end;c++){
                int curr = s.charAt(c)-'a';
                if(first[curr]<start){

                    valid = false;
                    break;
                }

                end = Math.max(last[curr],end);

            }
            if(valid == true){
                intervals.add(new int[]{start,end});
            }
        }

        intervals.sort((a,b)->Integer.compare(a[1],b[1]));

        ArrayList<String> result = new ArrayList<>();
        int preEnd=-1;
        for(int[]interval : intervals){
            if(interval[0]>preEnd){
                result.add(s.substring(interval[0],interval[1]+1));
                preEnd= interval[1];
            }

        }

        return result;
        
    }
}