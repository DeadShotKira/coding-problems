            int mid = (low + high) / 2;

            if (nums[mid] <= 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        int pos = nums.length - low;

        return Math.max(pos, neg);
    }
}

