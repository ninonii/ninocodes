# Valid Mountain Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers `arr`, return  *`true` if and only if it is a valid mountain array*.

Recall that arr is a mountain array if and only if:

- arr.length >= 3
- There exists some i with 0 < i < arr.length - 1 such that: arr[0] < arr[1] <... < arr[i - 1] < arr[i] arr[i] > arr[i + 1] >... > arr[arr.length - 1]

 

Original
Java
 **Example 1:** 

```
Input: arr = [2,1]
Output: false

```

 **Example 2:** 

```
Input: arr = [3,5,5]
Output: false

```

 **Example 3:** 

```
Input: arr = [0,3,2,1]
Output: true

```

 

 **Constraints:** 

- 1 <= arr.length <= 104
- 0 <= arr[i] <= 104

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 91.52%)  
**Memory:** 47.1 MB (beats 34.50%)  
**Submitted:** 2026-12-03T23:28:59.728Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/valid-mountain-array/)