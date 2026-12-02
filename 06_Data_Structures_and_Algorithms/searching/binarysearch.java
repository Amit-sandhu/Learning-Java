class binarysearch{
    static public void main(String[] args){
        int[] arr = {1,2,3,5,6,7,9,23,45,56};
        int target = 23;
        int low = 0;
        int high = arr.length-1;
        int mid = (low+(high-low))/2;
        int i = 0;
        while(low > high){
            if(mid == arr[i]){
                break;
            }
            else if(target>mid){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
            i++;
        }
        System.out.println(arr[i]);
    }
}