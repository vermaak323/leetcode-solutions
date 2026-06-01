class string1295 {
    public static int findNumbers(int[] nums) {
        int mainCount = 0;
        int flagCount = 0;
        for (int i = 0; i < nums.length; i++) {
            int element = nums[i];
            while (element > 0) {
                flagCount++;
                element = element / 10;
            }
            if (flagCount % 2 == 0) {
                mainCount++;

            }
            flagCount = 0;
        }
        return mainCount;
    }

    public static void main(String args[]) {
        int[] nums = { 437, 315, 322, 431, 686, 264, 442 };
        System.out.println(findNumbers(nums));

    }
}