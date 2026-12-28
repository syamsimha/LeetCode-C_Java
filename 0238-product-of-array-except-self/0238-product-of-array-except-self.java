class Solution {
    public int[] productExceptSelf(int[] nums) 
    {
        int size = nums.length;
        int answer[] = new int[size];

        int left = 1;
        int right = 1;
        for(int i = 0; i < size; i++)
        {
            answer[i] = left;
            left = left * nums[i];
        }
        for(int i = size - 1; i >= 0; i--)
        {
            answer[i] = answer[i] * right;
            right = right * nums[i];
        }

        return answer;
    }
}