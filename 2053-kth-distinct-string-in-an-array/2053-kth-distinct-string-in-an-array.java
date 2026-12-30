class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        HashMap<String,Integer> fr=new HashMap<>();
        for(String s: arr){
            fr.put(s,fr.getOrDefault(s,0)+1);
        }for(String s:arr){
            if(fr.get(s)==1){
                k--;
            }if(k==0){
                return s;

            }
            }
        
        return "";

    }
}