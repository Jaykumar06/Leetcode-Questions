class Solution {
public:
    bool isAnagram(string s, string t) {
        vector<int>counts(26,0);

        for( char & ch : s){
            counts[ch-'a']++;

        }
        for( char &ch: t){
            counts[ch-'a']--;
        }

        for( int &count : counts){
            if(count !=0)
            {
                return false;
            }

        }
        return true;
    }
};