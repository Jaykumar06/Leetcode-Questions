class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        return sumSubarrayMaxs(nums, n) - sumSubarrayMins(nums, n);
    }
    
    private long sumSubarrayMins(int[] arr, int n) {
        long result = 0;
        int[] ple = new int[n]; // Previous Less Element
        int[] nle = new int[n]; // Next Less Element
        
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        
        // Compute PLE
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                stack.pop();
            }
            ple[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        
        stack.clear();
        // Compute NLE
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            nle[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        
        // Contribution
        for (int i = 0; i < n; i++) {
            long left = i - ple[i];
            long right = nle[i] - i;
            result += (long)arr[i] * left * right;
        }
        
        return result;
    }
    
    private long sumSubarrayMaxs(int[] arr, int n) {
        long result = 0;
        int[] pge = new int[n]; // Previous Greater Element
        int[] nge = new int[n]; // Next Greater Element
        
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        
        // Compute PGE
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                stack.pop();
            }
            pge[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        
        stack.clear();
        // Compute NGE
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }
            nge[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        
        // Contribution
        for (int i = 0; i < n; i++) {
            long left = i - pge[i];
            long right = nge[i] - i;
            result += (long)arr[i] * left * right;
        }
        
        return result;
    }
}
