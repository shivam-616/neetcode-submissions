class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        dice={}
        for i in nums:
            dice[i] = dice.get(i , 0) + 1
        sorted_dict = dict(sorted(dice.items() , key = lambda item : item[1], reverse = True))
        answer = []
        print(sorted_dict)
        i = 0
        for i , key in enumerate(sorted_dict):
            if i>=k:
                break
            answer.append(key)
        return answer
      
