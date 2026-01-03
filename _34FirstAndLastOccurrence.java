public static void main(String[] args) {
		
		int[] nums = {5, 7, 7, 8, 8, 8, 10};
		int target = 8;
		logncomplexity(nums, target);
		
	}
	
	public static void logncomplexity(int[] nums, int target) {
		int l = 0, h = nums.length - 1, mid = 0;
		int[] res = {-1, -1};
		while (l <= h) {
			mid = (l+h)/2;
			if (target == nums[mid]) {
				res[0] = mid;
				h = mid - 1;
			} else if (nums[mid] < target) {
				l = mid + 1;
			} else {
				h = mid -1;
			}
		}
		
		l = 0;
		h = nums.length - 1;
		mid = 0;
		
		while (l <= h) {
			mid = (l+h)/2;
			if (target == nums[mid]) {
				res[1] = mid;
				l = mid + 1;
			} else if (nums[mid] < target) {
				l = mid + 1;
			} else {
				h = mid -1;
			}
		}
		System.out.println(Arrays.toString(res));
	}