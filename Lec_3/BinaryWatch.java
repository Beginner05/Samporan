package Lec_3;
import java.util.*;
public class BinaryWatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println(sol(4));
	}

	    public static  List<String> sol(int turnedOn) {
	        List<String> ans = new ArrayList<String>();
	        for (int h = 0; h < 12; ++h) {
	            for (int m = 0; m < 60; ++m) {
	                if (Integer.bitCount(h) + Integer.bitCount(m) == turnedOn) {
	                    ans.add(h + ":" + (m < 10 ? "0" : "") + m);
	                }
	            }
	        }
	        return ans;
	    }
	}

