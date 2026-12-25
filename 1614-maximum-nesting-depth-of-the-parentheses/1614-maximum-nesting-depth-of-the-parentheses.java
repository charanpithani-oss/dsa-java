class Solution {
    public int maxDepth(String s) {
        int max=0;
        int ct=0;
        for(char c:s.toCharArray()){
            if(c=='('){
                ct++;
                max=Math.max(max,ct);
            }else if(c==')') {
                ct--;
            }

        }
        return max;
        
    }
}