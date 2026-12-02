public class sliding{
    public static void main(String[] args) {
        int[] nums = {4,2,1,9,5,8};
        int k = 7;
        int left = 0;
        int right = k-1;
        int sum = 0;
        for(int i = 0 ;i<k;i++){
            sum+=nums[i];
        }
        int max = sum;
        for(int i = 0;i<nums.length-k;i++){
            sum -= nums[left];
            left += 1;
            right += 1;
            sum += nums[right];
            if (sum>max){
                max = sum;
            }
        }
        System.out.println(max);
    }
}
