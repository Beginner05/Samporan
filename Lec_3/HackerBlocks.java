package Lec_3;

public class HackerBlocks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a1[]= {1,4,7,9,10};
int a2[]= {5,8,16};
sol(a1,a2,0,0,0,true,"");
	}
	public static void sol(int a1[],int a2[],int idxa,int idxb,int prev,boolean flag,String ans)
	{
		if(flag&&ans.length()!=0)
		{
			System.out.println(ans);
		}
		if(flag)
		{
			for(int i=idxa;i<a1.length;i++)
			{
				if(a1[i]>prev)
				{
					sol(a1,a2,i+1,idxb,a1[i],false,ans+a1[i]+" ");
				}
			}
		}
		else {
			for(int i=idxb;i<a2.length;i++)
			{
				if(a2[i]>prev)
				{
					sol(a1,a2,idxa,i+1,a2[i],true,ans+a2[i]+" ");
				}
			}
		}
	}

}
