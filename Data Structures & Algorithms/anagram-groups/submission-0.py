class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        answer = []
        # In Java: boolean[] visited = new boolean[strs.length];
        visited = [False] * len(strs)
        
        for i in range(len(strs)):
            # If we have already grouped this string, skip it
            if visited[i]:
                continue
            
            # Start a new group
            temp = []
            temp.append(strs[i])
            visited[i] = True  # Mark current as visited
            
            for j in range(i + 1, len(strs)):
                if not visited[j]:
                    # Compare sorted versions (similar to Arrays.sort() in Java)
                    if sorted(strs[i]) == sorted(strs[j]):
                        temp.append(strs[j])
                        visited[j] = True # Mark as visited so we don't pick it again
            
            answer.append(temp)
            
        return answer