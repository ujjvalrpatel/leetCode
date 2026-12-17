
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> l = new ArrayList<>();
        List<Integer> m = new ArrayList<>();

        ans(l, m, candidates, target, 0, 0);
        return l;
    }

    void ans(List<List<Integer>> l, List<Integer> m, int[] candidates,
             int target, int index, int sum) {

        if (sum == target) {
            l.add(new ArrayList<>(m));
            return;
        }

        if (index == candidates.length || sum > target) {
            return;
        }

        m.add(candidates[index]);
          
        ans(l, m, candidates, target, index+1, sum + candidates[index]);

        m.remove(m.size() - 1);
        int i=index;
        while(i+1<candidates.length && candidates[i]==candidates[i+1]){
            i++;
        }
        index=i;
        ans(l, m, candidates, target, index + 1, sum);
    }
}
