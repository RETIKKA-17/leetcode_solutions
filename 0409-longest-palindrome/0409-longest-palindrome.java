
class Solution {
    public int longestPalindrome(String s) {

        int[] freq = new int[256];
        int count = 0;
        boolean oddFound = false;

        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);
            freq[ch]++;
        }

        for(int i = 0; i < freq.length; i++)
        {
            if(freq[i] % 2 == 0)
            {
                count += freq[i];
            }
            else if(freq[i] % 2 != 0)
            {
                count += freq[i] - 1;
                oddFound = true;
            }
        }

        if(oddFound)
        {
            count++;
        }

        return count;
    }
}
