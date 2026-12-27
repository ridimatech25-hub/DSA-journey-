class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int size=arr.length;
        TreeMap<Integer,Integer>map=new TreeMap<>();
      
        for(int i=0;i<size;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        TreeMap<Integer,Integer>freq=new TreeMap<>();
        for(TreeMap.Entry<Integer,Integer>e:map.entrySet()){
            if(freq.containsKey(e.getValue())){
                return false;
            }
            freq.put(e.getValue(),1);
        }
        return true;
    }
}