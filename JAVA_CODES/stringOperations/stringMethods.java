package stringOperations;

class stringMethods {
	 public static void main(String[] args) {
	        String str1 = "  Hello World  ";
	        String str2 = "hello world";
	        
	     // 🔹 1. Basic Methods
	        System.out.println(str1.length());
	        System.out.println(str1.charAt(2));
	        System.out.println(str1.substring(2));
	        System.out.println(str1.substring(2, 7));
	        System.out.println(str1.concat("!!!"));
	        
	     // 🔹 2. Comparison Methods
	        System.out.println(str1.equals(str2));
	        System.out.println(str1.equalsIgnoreCase(str2));
	        System.out.println(str1.compareTo(str2));
	        System.out.println(str1.compareToIgnoreCase(str2));
	        System.out.println(str1.indexOf('o'));
	        
	     // 🔹 3. Searching Methods\
	        System.out.println(str1.indexOf("world"));
	        System.out.println(str1.lastIndexOf("l"));
	        System.out.println(str1.contains("hello"));
	        System.out.println(str1.startsWith("  he"));
	        System.out.println(str1.endsWith("  "));
	        
	     // 🔹 4. Case Conversion
	        System.out.println(str1.toLowerCase());                 
	        System.out.println(str1.toUpperCase());
	        
	     // 🔹 5. Trimming and Replacing
	        System.out.println(str1.trim());                        
	        System.out.println(str1.replace('o','0'));             
	        System.out.println(str1.replace("hello","hi"));        
	        System.out.println(str1.replaceAll(" ","-"));          
	        System.out.println(str1.replaceFirst(" ","*")); 
	        
	        

	        
	 }
}
