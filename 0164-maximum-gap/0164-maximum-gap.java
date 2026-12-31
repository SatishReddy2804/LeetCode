class Solution {
    public int maximumGap(int[] nums) {
        int n=nums.length;
        if(n<2)return 0;
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int x:nums){
            min=Math.min(min,x);
            max=Math.max(max,x);
        }
        if(min==max)return 0;
        int gap=Math.max(1,(max-min+n-2)/(n-1));
        int size=(max-min)/gap+1;
        int[] low=new int[size];
        int[] high=new int[size];
        boolean[] used=new boolean[size];
        for(int x:nums){
            int index=(x-min)/gap;
            low[index]=used[index]?Math.min(low[index],x):x;
            high[index]=used[index]?Math.max(high[index],x):x;
            used[index]=true;
        }
        int ans=0;
        int prev=min;
        for(int i=0;i<size;i++){
            if(!used[i])continue;
            ans=Math.max(ans,low[i]-prev);
            prev=high[i];
        }
        return ans;
    }
}