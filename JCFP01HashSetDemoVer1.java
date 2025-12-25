import java.util.*;
class Main
{
	public static void main(String[] args)
	{
		HashSet h=new HashSet();// default capacity=16
				h.add("B");
				h.add("D");
				h.add("C");
				h.add("Z");
				h.add(null);// is it possible?
				h.add(10);
				h.add("B");// check this duplicate is added?
				// if NOT is it COMPILE_TIME ERROR? or RUN_TIME error?
				
		System.out.println(h);// can not predict the order(as per Hasing)
	}
}