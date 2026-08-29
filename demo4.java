package day5;

import java.util.HashSet;

public class demo4 {
	public static void main(String[] args) {
		HashSet set=new HashSet();
		System.out.println("initial size of hashset before adding elemnets :"+ set.size());
		System.out.println("Hashset is empty before adding values:"+set.isEmpty());
		System.out.println("contents of hashset before adding values :" +set);
		set.add("c");
		set.add("b");
		set.add("u");
		set.add("o");
		set.add("null");
		System.out.println("size of hashset after adding elements :"+set.size());
		System.out.println("hashset is empty after adding values:"+set.isEmpty());
		System.out.println("contents of hashset after adding values:"+set);
		boolean b1=set.contains("e");
		System.out.println("value e is present"+b1);
		boolean b2=set.contains("r");
		System.out.println("value r is present"+b2);
		set.remove("b");
		System.out.println("size of hashset after deletion:"+set.isEmpty());
		System.out.println("contents of hashset after deletion:"+set);
		set.clear();
		System.out.println("size of hashset after clearing:"+set.isEmpty());
		System.out.println("contents of hashset after clearing :"+set);
		
		}

}
