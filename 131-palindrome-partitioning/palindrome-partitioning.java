class Solution {
    List<List<String>> a=new ArrayList<>();
    List<String> sb=new ArrayList<>();
    public List<List<String>> partition(String s) {
        ans(s,0);
        return a;
    }
    void ans(String s,int i){
        if(i==s.length()){
            a.add(new ArrayList<>(sb));
            return;
        }
        for(int j=i;j<s.length();j++){
            if(pali(s,i,j)){
                sb.add(s.substring(i,j+1));
                ans(s,j+1);
                sb.remove(sb.size()-1);
            }
        }
    }
    boolean pali(String s,int i,int j){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j))
            return false;
            i++;j--;
        }
        return true;
    }
}