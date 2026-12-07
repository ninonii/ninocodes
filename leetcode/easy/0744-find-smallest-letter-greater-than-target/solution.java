class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int left= 0;
        int right = letters.length -1;

        while(left<=right){
            int Mid = left + (right-left)/2;
            if (letters[Mid] <= target){
                left = Mid+1;
            }
            else{
                right= Mid-1;
            }
        }
        return letters[left % letters.length];
        
    }
}