class Solution {
    public int bulbSwitch(int n) {
        int low=0;
        int high=n/2+1;
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(mid<=Math.sqrt(n)){
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
    }
}