class Solution {
    public static int ncr(int n, int r) {
        int res = 1;
        for (int i = 0; i < r; i++) {
            res = res * (n - i);
            res = res / (i + 1);
        }
        return res;

    }

    public List<List<Integer>> generate(int n) {
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ArrayList<Integer> arr=new ArrayList<>();
            for(int j=0;j<=i;j++){
                arr.add(ncr(i,j));
            }
            ans.add(arr);

        }
        return ans;

    }
}