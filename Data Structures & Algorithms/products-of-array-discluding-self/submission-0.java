class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] forward = new int[nums.length];
        forward[0] = nums[0];

        int[] backward = new int[nums.length];
        backward[nums.length-1] = nums[nums.length-1]; 

        int ans[] = new int[nums.length];

        for(int i = 1 ;i <nums.length; i++){
            forward[i]= forward[i-1] * nums[i];
        }
        for(int i = nums.length-2 ;i>=0; i--){
            backward[i]= backward[i+1] * nums[i];
        }
        System.out.println(Arrays.toString(forward) + " ||||| " + Arrays.toString(forward));
        ans[0] = backward[1];
        ans[nums.length-1] = forward[nums.length-2];


        for (int i = 1 ; i<ans.length-1;i++){
            ans[i] = forward[i-1] * backward[i+1];
        }
        return ans;
    }
}  
