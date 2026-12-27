class Solution {
    public int longestConsecutive(int[] nums) {
        int size=nums.length;
        if(size==0){
            return 0;
        }
        TreeMap<Integer,Integer>map=new TreeMap<>();
        for(int i=0;i<size;i++){
            map.put(nums[i],1);
        }
        int pre = -1000000000;
        int cnt = 1;
        int ans=1;

        for(TreeMap.Entry<Integer,Integer>e:map.entrySet()){
            if(pre+1==e.getKey()){
                cnt++;
            }
            else{
                ans=Math.max(ans,cnt);
                cnt=1;
            }
            pre=e.getKey();
        }
                ans=Math.max(ans,cnt);
        return ans;
    }
}