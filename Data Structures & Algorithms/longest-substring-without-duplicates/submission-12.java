class Solution {
    public int lengthOfLongestSubstring(String s) {
        ArrayList<Character> ls = new ArrayList<>();
        if(s.length() == 0 || s.length() == 1){
            return s.length();
        }
        int i = 0;
        int j = 0;
        int size = s.length();
        int max_count=0;
        int count = 0;

        while(j<size){
            char ch = s.charAt(j);

            if(ls.contains(ch)){
                while(ls.contains(ch)){
                    ls.remove(0);
                    count-=1;
                    i++;
                }
            }
            count+=1;
            j++;
            ls.add(ch);
            if(max_count < count){
            max_count = count;
            }   
        }  
        return max_count;
    }
}