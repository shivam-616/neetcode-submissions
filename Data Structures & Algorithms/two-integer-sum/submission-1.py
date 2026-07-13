class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        dict_num = {}

        for i , j in enumerate(nums):
            diff = target - j
            if diff in dict_num:
                return [dict_num[diff] , i]        
            dict_num[j] = i
        return[]