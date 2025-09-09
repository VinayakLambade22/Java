public class Search_inRotatedSortedArray { // Leetcode 33 this code accepted 
    public int search(int[] arr, int target) { // O(log n)
        int n = arr.length;

        int left = 0;
        int right = n-1;

        while(left < right){
            int mid = (left + right)/2;

            if(arr[mid] > arr[right]){ // should not possible 
                left = mid + 1;
            } else {
                right = mid;
            }
        }    // left == right

        int shift = left;

        left = 0;
        right = n-1;

        while(left <= right){
            int mid = (left+right)/2;

            int realMid = (mid + shift) % n;

            if(arr[realMid] == target){
                return realMid;
            } else if(arr[realMid] < target){
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}
