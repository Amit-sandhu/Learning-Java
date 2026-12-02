public class sliding2{
    public static void main(String[] args) {
        int[] nums = {4,2,2,2,4,6,1,9,5,8};
        int k = 3;
        int left = 0;
        int right = k-1;
        int sum = 0;
        int fsum = 0;
        for(int i = 0 ;i<k;i++){
            sum+=nums[i];
        }
        fsum+=sum;

        for(int i = 0;i<nums.length-k;i++){
            sum -= nums[left];
            left += 1;
            right += 1;
            sum += nums[right];
            fsum+=sum;
        }
        System.out.println(fsum/(nums.length-k+1));
    }
}
