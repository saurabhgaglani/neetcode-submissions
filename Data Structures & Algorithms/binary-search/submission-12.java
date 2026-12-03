class Solution {
    public int search(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int left = 0;
        int right = n;
        int mid = (left+right) /2;

        while(right-left > 1){
            mid = (left+right) / 2;
            if(nums[mid] == target) return mid;
            else if(nums[mid] > target) right = mid;
            else if(nums[mid] < target) left = mid;
        }
        return nums[left]!=target? -1 :left;
    }
}
