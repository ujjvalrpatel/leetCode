class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int max2=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                int k=(int)(s.charAt(i)-'0');
                if(k>max){
                    max2=max;
                    max=k;
                }
                else if(k>max2&&k!=max){
                    max2=k;
                }

            }
        }
        
        return max2;
    }
}