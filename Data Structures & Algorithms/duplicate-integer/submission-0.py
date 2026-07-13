class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        d = {}
        for i in nums:
            d[i]=d.get(i , 0 )+1;
            if(d.get(i)>=2):
                return True
        return False;
        