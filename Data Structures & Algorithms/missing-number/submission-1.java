class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int s1=0;
        for(int i=0;i<n;i++){
            s1+=nums[i];
        }
        int s2=0;
        for(int i=0;i<=n;i++){
            s2+=i;
        }
        if(s1==s2)
            return 0;
        else
            return s2-s1;
    }
}
