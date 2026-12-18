class Solution {
    public List<String> letterCombinations(String digits) {
        String[] a={"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> s=new ArrayList<>();
        StringBuffer sb=new StringBuffer();
        ans(s,a,digits,sb,0);
        return s;
    }
    void ans(List<String> s,String[] a,String digits,StringBuffer sb,int i){
        if(i==digits.length()){
            s.add(new String(sb));
            return;
        }
        int x=(int)(digits.charAt(i)-'0');
        for(int i1=0;i1<a[x-2].length();i1++){
            sb.append(a[x-2].charAt(i1));
            ans(s,a,digits,sb,i+1);
            sb.deleteCharAt(sb.length()-1);
        }
    }

}