package Lec_1;

public class SearchInRotatedRortedArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {4,5,6,7,0,1,2};
int trgt=0;
		sol(arr,trgt);
	}

	public static int sol(int arr[],int trgt)
	{
		int lo=0;
		int hi=arr.length-1;
		while(lo<=hi)
		{
			
			int mid=(lo+hi)/2;
			if(arr[mid]==trgt)
			{
				return mid;
			}
			if(arr[lo]<=arr[mid])
			{
//				lo to mid array sorted h 
				if(trgt>=arr[lo]&&trgt<arr[mid])
				{
					hi=mid-1;
				}
				else {
					lo=mid+1;
				}
			}
			else if(arr[mid]<arr[hi])
			{
				
				if(arr[mid]<trgt&&trgt<=arr[hi])
				{
					lo=mid+1;
				}
				else {
					hi=mid-1;
				}
			}
		}
		return -1;
	}
	}
