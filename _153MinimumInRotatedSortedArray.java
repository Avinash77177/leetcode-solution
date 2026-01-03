public static void main(String[] args) {
		int[] nums = {3, 4, 5, 1, 2};
		System.out.println(smallestElement(nums));

	}
	
	public static int smallestElement(int[] nums) {
		int l = 0, h = nums.length - 1, mid = 0;
		int ans = Integer.MAX_VALUE;
		while(l<=h) {
			mid = (l + h)/2;
			if(nums[l] <= nums[mid]) {
				ans = Math.min(ans, nums[l]);
				l = mid + 1;
			} else {
				ans = Math.min(ans, nums[mid]);
				h = mid - 1;
			}
		}
		return ans;
	}