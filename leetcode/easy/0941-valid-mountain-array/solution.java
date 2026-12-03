class Solution {
    public boolean validMountainArray(int[] arr) {
        int n = arr.length;
        if(n<3){
            return false;
        }
        int left = 0;
        int right = n-1;

        while(left+1<n && arr[left] <arr[left+1]){
            left++;
        }
        while (right>0 && arr[right-1] >arr[right]){
            right --;
        }
        return left>0 && right<n-1 && left== right;
}

        public static void main(String[] args) {
        Solution sol = new Solution();
        
        int[] valid = {0, 3, 2, 1};
        int[] invalidFlat = {3, 5, 5};
        int[] invalidMonotonic = {0, 1, 2, 3};

        System.out.println(sol.validMountainArray(valid));           
        System.out.println(sol.validMountainArray(invalidFlat));      
        System.out.println(sol.validMountainArray(invalidMonotonic));
        
    }
}