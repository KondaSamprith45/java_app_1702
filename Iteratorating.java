package java_app_170226.classroom;
import java.util.HashSet;
import java.util.Iterator;
public class Iteratorating {
	public static void main(String[] args) {
		HashSet hashSet = new HashSet();
		hashSet.add(10);
		hashSet.add(10.12);
		hashSet.add('e');
		hashSet.add(true);
		hashSet.add("Hello");
		hashSet.add(20);
		hashSet.add("Hi");
		
		Iterator iterator = hashSet.iterator();
		while(iterator.hasNext()) {
			Object obj = iterator.next();
			
			//AUTOUNBOXING
			if (obj instanceof Integer) {
				int i = (Integer) obj;
				System.out.println("int: " + i);
			} else if (obj instanceof Double) {
				double d = (Double) obj;
				System.out.println("double: " + d);
			} else if (obj instanceof Character) {
				char c = (Character) obj;
				System.out.println("char: " + c);
			} else if (obj instanceof Boolean) {
				boolean b = (Boolean) obj;
				System.out.println("boolean: " + b);
			} else if (obj instanceof String) {
				String s = (String) obj;
				System.out.println("String: " + s);
			}
		}
		
		/*Iterator iterator = hashSet.iterator();
		while(iterator.hasNext()) {
			Object obj = iterator.next();
			
			if (obj instanceof Integer) {
				Integer i = (Integer) obj;//DOWNCASTING
				System.out.println("Integer: " + i);
			} else if (obj instanceof Double) {
				Double d = (Double) obj;
				System.out.println("Double: " + d);
			} else if (obj instanceof Character) {
				Character c = (Character) obj;
				System.out.println("Character: " + c);
			} else if (obj instanceof Boolean) {
				Boolean b = (Boolean) obj;
				System.out.println("Boolean: " + b);
			} else if (obj instanceof String) {
				String s = (String) obj;
				System.out.println("String: " + s);
			}
		}*/
	
		/*Iterator iterator = hashSet.iterator();
		while(iterator.hasNext()) {
			Object obj = iterator.next();
			
			System.out.println(obj);
		}*/
	}
}