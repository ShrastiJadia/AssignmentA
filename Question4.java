package AssignmentA;

public class Question4 
{
	public static void stringBufferApply()
	{
		StringBuffer sBuffer=new StringBuffer();
		sBuffer.append('S');
		sBuffer.append('h');

		sBuffer.append('u');

		sBuffer.append('b');

		sBuffer.append('h');
		sBuffer.append('i');
		System.out.println(sBuffer);
		System.out.println(sBuffer.length());
         System.out.println(sBuffer.reverse());
         System.out.println(sBuffer.capacity());
         System.out.println(sBuffer.deleteCharAt(3));

	}
	public static void methodApply()
	{
		String s="Shrasti";
		String s2="sHraSTI";
		System.out.println(s.length());
		System.out.println(s.toLowerCase());
		System.out.println(s.toUpperCase());
		System.out.println(s.charAt(0));
		System.out.println(s.substring(0, 2));
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
		System.out.println(s.indexOf(0));
		System.out.println(s.lastIndexOf(4));
		System.out.println(s.concat(s2));
		System.out.println(s.trim());
		System.out.println();
	}
	public static void stringBuilderCheck()
	{
		  StringBuilder sb = new StringBuilder("  Hello Java World  ");
	        StringBuilder sb2 = new StringBuilder("Hello Java World");

	        System.out.println("Length: " + sb.length());

	        System.out.println("Is Empty: " + (sb.length() == 0));

	        System.out.println("Character at index 2: " + sb.charAt(2));

	        System.out.println("toString(): " + sb.toString());

	        System.out.println("Equals: " + sb.toString().trim().equals(sb2.toString()));

	        System.out.println("CompareTo: " + sb2.toString().compareTo("Hello"));

	        System.out.println("Contains 'Java': " + sb.toString().contains("Java"));

	        System.out.println("IndexOf 'o': " + sb.toString().indexOf('o'));

	        System.out.println("StartsWith 'Hello': " + sb.toString().trim().startsWith("Hello"));
	        System.out.println("EndsWith 'World': " + sb.toString().trim().endsWith("World"));

	        System.out.println("Substring: " + sb.substring(2, 7));
	        System.out.println("Lowercase: " + sb.toString().toLowerCase());
	        System.out.println("Trimmed: '" + sb.toString().trim() + "'");
	        
	}
	public static void main(String[] args)
	{
     stringBufferApply();
     methodApply();
     stringBuilderCheck();
     
	}

}
