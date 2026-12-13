class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans=new ArrayList<>();
        ans.add(1);
        long temp=1;
        for(int i=1;i<=rowIndex;i++){
            temp*=rowIndex-i+1;
            temp/=i;
            ans.add((int)temp);
        }
        
        return ans;
    }
}