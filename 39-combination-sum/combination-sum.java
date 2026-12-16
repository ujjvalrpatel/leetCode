class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> l=new ArrayList<>();
        List<Integer> m=new ArrayList<>();
        ans(l,m,candidates,target,0,0);
        return l;
    }
    void ans(List<List<Integer>> l,List<Integer> m,int[] candidates, int target,int index,int sum){
        if(index==candidates.length){
            if(sum==target){
                l.add(new ArrayList(m));
                
            }return;
        }
        if(sum<=target){
            
            m.add(candidates[index]);
            ans(l,m,candidates,target,index,sum+candidates[index]);
            m.remove(m.size()-1);
            ans(l,m,candidates,target,index+1,sum);
        }

    }
}