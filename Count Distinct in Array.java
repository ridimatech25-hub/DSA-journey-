class Solution {
    public int countDistinct(int arr[]) {
        // code here
      HashMap<Integer ,Integer> ma=new HashMap<>();
      for(int i=0;i<arr.length;i++){
          ma.put(arr[i],1);
      }
      return ma.size();
    }
}