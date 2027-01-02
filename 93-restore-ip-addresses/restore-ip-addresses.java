class Solution {
    void recursion(String sn,String s,int i,int n,List<String> ans,int num,int dot,boolean strtz){
        if(i>=n ){
           if(sn.length()==n+3) ans.add(sn);
            return;
        }


        if(dot>3)return;
        num=(num*10+(s.charAt(i)-'0'));
        
        if(strtz)return;//if current segment already starts with zero then return

        if(num>255)return;

        boolean strt=(num==0);
        recursion(sn+s.charAt(i),s,i+1,n,ans,num,dot,strt);

        if(i!=n-1) recursion(sn+s.charAt(i)+'.',s,i+1,n,ans,0,dot+1,false);
        

    }
    public List<String> restoreIpAddresses(String s) {
        List<String> ans=new ArrayList<>();
        recursion("",s,0,s.length(),ans,0,0,false);
        return ans;
    }
}