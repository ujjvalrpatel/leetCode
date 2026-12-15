class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> s=new ArrayList<>();
        List<Integer> s1=new ArrayList<>();
        a(s,s1,nums,nums.length,0);
        return s;
    }
    public void a(List<List<Integer>> s,List<Integer> s1,int[] nums,int n,int i){
            if(i==n){
                s.add(new ArrayList(s1));
                return;
            }
            a(s,s1,nums,n,i+1);
            s1.add(nums[i]);
            a(s,s1,nums,n,i+1);
            s1.remove(s1.size() - 1);
    }
}