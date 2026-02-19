package java_app_170226.classroom;


import java.util.HashSet;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class hashingSet {
	public static void main(String[] args) {
		HashSet hashSet = new HashSet();
		hashSet.add(10);
		hashSet.add(10.12);
		hashSet.add('e');
		hashSet.add(true);
		hashSet.add("Hello");
		hashSet.add(10);
		hashSet.add("10");
		hashSet.add(20);
		hashSet.add("Hi");
		System.out.println(hashSet);
		
		LinkedHashSet linkHashSet = new LinkedHashSet();
		linkHashSet.add(10);
		linkHashSet.add(10.12);
		linkHashSet.add('e');
		linkHashSet.add(true);
		linkHashSet.add("Hello");
		linkHashSet.add(10);
		linkHashSet.add("10");
		linkHashSet.add(20);
		linkHashSet.add("Hi");
		System.out.println(linkHashSet);
		
		TreeSet treeSet1 = new TreeSet();
		treeSet1.add(30);
		treeSet1.add(40);
		treeSet1.add(10);
		treeSet1.add(50);
		treeSet1.add(20);
		treeSet1.add(10);
		System.out.println(treeSet1);
		
		TreeSet treeSet2 = new TreeSet();
		treeSet2.add("Abc");
		treeSet2.add("Acb");
		treeSet2.add("Pqr");
		treeSet2.add("pqr");
		treeSet2.add("acb");
		treeSet2.add("abc");
		System.out.println(treeSet2);
		
		TreeSet treeSet3 = new TreeSet();
		treeSet3.add('p');
		treeSet3.add('m');
		treeSet3.add('c');
		treeSet3.add('a');
		treeSet3.add('e');
		System.out.println(treeSet3);
	}
}