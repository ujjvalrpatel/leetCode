class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> l=new ArrayList<>();
        List<Integer> a=new ArrayList<>();
        ans (l,a,nums,0);
        return l;
    }
    void ans(List<List<Integer>> l,List<Integer> a,int[] nums,int index){
        if(index==nums.length){
            l.add(new ArrayList(a));
            return;
        }
        a.add(nums[index]);
        ans(l,a,nums,index+1);
        a.remove(a.size()-1);
        int i=index;
        while(i+1<nums.length && nums[i]==nums[i+1]){
            i++;
        }
        index=i;
        ans(l,a,nums,index+1);
    }
}