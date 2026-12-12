class Solution {
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public void moveZeroes(int[] nums) {

        int i = 0, j = 0;
        int n = nums.length;
        while (j < n) {
            if (nums[i] == 0 && nums[j] != 0) {
                swap(nums, i, j);
                i++;
            } else if(nums[i]!=0)i++;
            j++;
        }
    }
}

// i,j 
// 0,1,0,3,12
//   i,  j
// 1,0,0,3,12
//    i.    j
// 1,3,0,0,12