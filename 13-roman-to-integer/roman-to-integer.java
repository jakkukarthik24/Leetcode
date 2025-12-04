class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> map = Map.of(
            'I', 1, 'V', 5, 'X', 10,
            'L', 50, 'C', 100, 'D', 500, 'M', 1000
        );
        int prev=0;
        int ans=0;
        for(int i=0;i<s.length();i++){
            int curr=map.get(s.charAt(i));
            if(curr>prev){
                ans+=curr-prev-prev;
                prev=curr;
            }
            else{
                ans+=curr;
                prev=curr;
            }
        }
        return ans;
    }
}