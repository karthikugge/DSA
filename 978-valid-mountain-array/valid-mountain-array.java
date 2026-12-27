class Solution {
    public boolean validMountainArray(int[] arr) {
        if (arr.length < 3) {
            return false;
        }

        if (arr[0] >= arr[1]) {
            return false;
        }

        int count = 0;

        for (int i = 0; i < arr.length - 1; i++) {

            if (arr[i] == arr[i+1]) {
                return false;
            }

            if (count == 0) {
                if (arr[i+1] < arr[i]) {
                    count++;
                }
            }

            if (count == 1) {
                if (arr[i+1] > arr[i]) {
                    return false;
                }
            }
        }

        return count == 1;
    }
}