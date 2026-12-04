class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int i;
        int[] freq =  new int[26];
        for(i=0;i<magazine.length();i++)
        {
            freq[magazine.charAt(i)-'a']++;
        }
        for(i=0;i<ransomNote.length();i++)
        {
            freq[ransomNote.charAt(i)-'a']--;
        if(freq[ransomNote.charAt(i) - 'a'] < 0)
        {
            return false;
        }
    }
    return true;
}
}