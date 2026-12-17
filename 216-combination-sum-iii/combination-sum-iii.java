class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        int[] p={1,2,3,4,5,6,7,8,9};
        List<List<Integer>> l=new ArrayList<>();
        List<Integer> a=new ArrayList<>();
        ans(l,a,k,n,p,0,0);
        return l;
        
    }
    void ans(List<List<Integer>> l,List<Integer> a,int k,int n,int[] p,int sum,int index){
        if(a.size()==k){
            if(sum==n){
                l.add(new ArrayList(a));
            }
            return;
        }
        if(sum>n || index==p.length){
            return;
        }
        a.add(p[index]);
        ans(l,a,k,n,p,sum+p[index],index+1);
        a.remove(a.size()-1);
        ans(l,a,k,n,p,sum,index+1);

    }
}