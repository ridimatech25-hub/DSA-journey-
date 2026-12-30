class binarySearch1 {
    public int binarySearch(int[] arr, int k) {
        // code here
        int start = 0 ;
        int end = arr.length - 1;
        int mid = start + (end-start)/2;
        
        while(start <= end){
            if(arr[mid] == k){
                return mid;
            }
            else if(k > arr[mid]){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
            mid = (start + end) / 2;
        }
        return -1;
    }
}