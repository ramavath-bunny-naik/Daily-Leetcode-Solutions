class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res=new ArrayList<>();
        
        bt(n,0,0,"",res);
        return res;
        
    }
    void bt(int n,int open,int close,String str,List<String> res){
        if(str.length()==n*2){
            res.add(str);
            return;
        }
        if(open<n){
     bt(n,open+1,close ,str+"(",res);

        }
        if(close<open){
      bt(n,open,close+1,str+")",res);

        }
        
    }
}