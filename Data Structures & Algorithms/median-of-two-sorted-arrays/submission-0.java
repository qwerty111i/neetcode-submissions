class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int totalLength = nums1.length + nums2.length;

        int nums1Pointer = 0;
        int nums2Pointer = 0;

        int prev = 0;
        int curr = 0;
        for (int i = 0; i <= totalLength / 2; i++) {
            if (nums1.length > nums1Pointer && nums2.length > nums2Pointer) {
                if (nums1[nums1Pointer] > nums2[nums2Pointer]) {
                    prev = curr;
                    curr = nums2[nums2Pointer];
                    nums2Pointer++;
                } else {
                    prev = curr;
                    curr = nums1[nums1Pointer];
                    nums1Pointer++;
                }
            } else if (nums1.length > nums1Pointer) {
                prev = curr;
                curr = nums1[nums1Pointer];
                nums1Pointer++;
            } else {
                prev = curr;
                curr = nums2[nums2Pointer];
                nums2Pointer++;
            }
        }

        if (totalLength % 2 == 0) {
            return (curr + prev) / 2.0;
        } else {
            return curr;
        }
    }
}
