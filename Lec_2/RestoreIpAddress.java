package Lec_2;
import java.util.*;
public class RestoreIpAddress {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str="25525511135";
List<String>list=new ArrayList();
		sol(str,"",0,list);
		System.out.println(list);
	}
    public static void sol(String str,String ans,int cnt,List<String>list)
    {
        if(str.length()==0&&cnt==4)
        {
            list.add(ans.substring(0,ans.length()-1));
            return;
        }
        for(int i=0;i<str.length();i++)
        {
String val=str.substring(0,i+1);
if(val.length()>1&&val.charAt(0)=='0')return;
if(Long.parseLong(val)>255)
{
return ;
}
sol(str.substring(i+1),ans+val+".",cnt+1,list);
        }
    }
}


