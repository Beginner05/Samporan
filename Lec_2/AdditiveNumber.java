package Lec_2;

public class AdditiveNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
sol("112358",0,0,0);
	}
    public static boolean sol(String str,long a,long b,int cnt)
    {
        if(cnt>2&&str.length()==0)return true;
        if(cnt==0)
        {
            for(int i=0;i<str.length()-2/2;i++)
            {
                String val=str.substring(0,i+1);
                if(val.length()>1&&val.charAt(0)=='0')return false;
        
                boolean ans=sol(str.substring(i+1),Long.parseLong(val),b,cnt+1);
            if(ans)return true;
            }
            return false;
        }
        if(cnt==1)
        {
            for(int i=0;i<((str.length()-1)/2);i++)
            {
                String val=str.substring(0,i+1);
                if(val.length()>1&&val.charAt(0)=='0')return false;
boolean ans=sol(str.substring(i+1),a,Long.parseLong(val),cnt+1);
if(ans==true)return true;
            }
            return false;
        }
        else{
            for(int i=0;i<str.length();i++)
            {
                String val=str.substring(0,i+1);
                if(val.length()>1&&val.charAt(0)=='0')return false;
                if(a+b==Long.parseLong(val))
                return sol(str.substring(i+1),b,Long.parseLong(val),cnt+1);
            if(a+b<Long.parseLong(val))return false;
            }
        }
        return false;





    }
}


