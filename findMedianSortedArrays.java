class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        
        // First array should be of smaller length
        if (m < n) {
            return findMedianSortedArrays(nums2, nums1);
        }
        
        int low = 0, high = n;
        while (low <= high) {
            // Finding the position of partition in both arrays
            int parX = low + (high - low) / 2;
            int parY = ((n + m + 1) / 2) - parX;
            
            // Handling base cases
            // The boundaries of these partitions will have max and min values
            // Calculate both for both arrays
            int maxLeftX = (parX == 0) ? Integer.MIN_VALUE : nums1[parX - 1];
            int minRightX = (parX == n) ? Integer.MAX_VALUE : nums1[parX];
            
            int maxLeftY = (parY == 0) ? Integer.MIN_VALUE : nums2[parY - 1];
            int minRightY = (parY == m) ? Integer.MAX_VALUE : nums2[parY];
            
            // Checking if left partition is smaller than right partition
            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                // Condition satisfies
                // Return median according to size
                if ((n + m) % 2 == 0) {
                    return (Math.max(maxLeftX, maxLeftY) + Math.min(minRightX, minRightY)) / 2.0;
                } else {
                    return Math.max(maxLeftX, maxLeftY);
                }
            } else if (maxLeftX > minRightY) {
                high = parX - 1;
            } else {
                low = parX + 1;
            }
        }
        
        // This line should never be reached if the input arrays are sorted
        throw new IllegalArgumentException("Input arrays are not sorted.");
    }
}
