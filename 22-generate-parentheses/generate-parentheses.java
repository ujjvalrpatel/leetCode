class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        StringBuffer sb=new StringBuffer();
        s(ans,0,0,n,sb);
        return ans;
    }
    void s(List<String> ans,int o,int c,int n,StringBuffer sb){
            if(o==n && c==n){
                ans.add(new String(sb));
                return;
            }
            if(o<n){
                sb.append("(");
                s(ans,o+1,c,n,sb);
                sb.deleteCharAt(sb.length()-1);
            }
            if(c<o){
                sb.append(")");
                s(ans,o,c+1,n,sb);
                sb.deleteCharAt(sb.length()-1);
            }
        }
}