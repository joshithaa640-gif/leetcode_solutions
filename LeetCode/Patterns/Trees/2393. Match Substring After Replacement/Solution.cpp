class Solution {
public:
    bool matchReplacement(string s, string sub, vector<vector<char>>& mappings) {
        bool mp[128][128]={};
        for(int i=0;i<128;i++){
            mp[i][i]=true;
        }
       for (auto &v:mappings){
        mp[v[0]][v[1]]=true;
       }
       int n=s.size();
       int m=sub.size();
       for(int i=0;i+m<=n;i++){
        bool ok=true;
       
            for(int j=0;j<m;j++){
                if(!mp[sub[j]][s[i+j]]){
                    ok=false;
                    break;
                }
            }
            if(ok) return true;
        }
        return false;
       }
    
};