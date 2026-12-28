class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        {
            return false;
        }
        int charset[] = new int[26];
        for(int i=0;i<s.length();i++)
        {
            charset[s.charAt(i)-'a']++;
            charset[t.charAt(i)-'a']--;

        }
        for(int i=0;i<26;i++)
        {
            if(charset[i]!=0)
            {
                return false;
            }
        }
        return true;

    }
}