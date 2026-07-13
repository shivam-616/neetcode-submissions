class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        ans = 0
        count =0 
        for i in nums:
            if not ((i-1) in nums):
                count = 0
                while i in nums:
                    count =count +1
                    i = i+1
            ans = max(count , ans)
        return ans