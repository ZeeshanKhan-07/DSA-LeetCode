class Solution {
    public long maxProduct(int[] nums) {
        long largest = Integer.MIN_VALUE;
        long secondLargest = Integer.MIN_VALUE;
        for(int num : nums) {
            int abs = Math.abs(num);
            if(abs > largest) {
                secondLargest = largest;
                largest = abs;
            } else if (abs > secondLargest) {
                secondLargest = abs;
            }
        }

        return 1L * largest * secondLargest * 100000L;
    }
}