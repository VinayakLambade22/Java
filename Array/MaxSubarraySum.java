public class MaxSubarraySum {
    public static void maxSubarray(int numbers[]) { //O(N^)
        int currSum = 0; 
        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<numbers.length; i++) {
            int start = i;
            for(int j=i; j<numbers.length; j++) {
                int end = j;
                currSum = 0;
                for(int k=start; k<=end; k++) {
                    currSum += numbers[k];
                }
                System.out.println(currSum);
                if(maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("max sum = " +maxSum);
    }

    public static void maxSubArray1(int numbers[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[numbers.length];

        prefix[0] = numbers[0];
        //calculate prefix array
        for(int i=1; i<prefix.length; i++) {
            prefix[i] = prefix[i-1] + numbers[i];
        }

        for(int i=0; i<numbers.length; i++) {
            int start = i;
            for(int j=i; j<numbers.length; j++) {
                int end = j;

                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];

                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }

        System.out.println("max sum = " +maxSum);
    }
    
    public static int maxSubArray2(int numbers[]) { //O(n) time and O(1) space complexcity
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int num : numbers) {
            currSum = Math.max(num, currSum + num);
            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }
    public static void main(String[] args) {
        int numbers[] = {1, -2, 6, -1, 3};
       // maxSubarray(numbers);
        // maxSubArray1(numbers);
       System.out.println(maxSubArray2(numbers));
    }
}