class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Hamesha chhoti array pe binary search karo
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length, n = nums2.length;
        int half = (m + n + 1) / 2;       // left half me kitne elements honge
        int lo = 0, hi = m;

        while (lo <= hi) {
            int i = (lo + hi) >>> 1;      // nums1 se left me kitne
            int j = half - i;             // nums2 se left me kitne

            // Cut ke aas-paas ke 4 elements (boundary pe sentinel)
            int l1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int r1 = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int l2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int r2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            if (l1 <= r2 && l2 <= r1) {                  // sahi partition mil gaya
                if ((m + n) % 2 == 1) {
                    return Math.max(l1, l2);
                }
                return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
            } else if (l1 > r2) {
                hi = i - 1;                              // nums1 se bahut zyada liya, i kam karo
            } else {
                lo = i + 1;                              // nums1 se kam liya, i badhao
            }
        }
        throw new IllegalArgumentException("Input arrays sorted nahi hain");
    }
}