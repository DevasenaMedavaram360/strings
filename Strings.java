import java.util.stream.Collectors;

public class Strings {
//	public static void permute(String str,String result)
//	{
//		
//		if(str.length()==0) 
//		{
//			System.out.println(result+" "+count);
//			count++;
//			return;
//		}
//		for(int i=0;i<str.length();i++)
//		{
//			char current=str.charAt(i);
//			
//			String remain=str.substring(0,i)+str.substring(i+1);
//			permute(remain,result+current);
//		}
//	}
	public static boolean isPalindrome(String s)
	{
		int start=0;
		int end=s.length()-1;
		while(start<end)
		{
			if(s.charAt(start) != s.charAt(end))
			{
				return false;
			}
			start++;
			end--;
		}
		return true;
	}
	static int count=0;
	public static void main(String[] args) {
		
		String str="medavaram";
		String reverse="";
		
//		for(int i=str.length()-1;i>=0;i--) {
//			reverse +=str.charAt(i);
//			count++;
//		}
//		System.out.println(reverse);
//		if(str.equalsIgnoreCase(reverse)) {
//			System.out.println("it's palindrome");
//		}
//		else {
//			System.out.println("it's not palindrome");
//
//		}
//		System.out.println("count of characters: " +count);
		int count_v=0;
		int count_c=0;
		String message="hello devasena very good morning";
//		for(int i=0;i<message.length();i++) {
//			String[] words=message.split(" ");
//			count=words.length;
//		}System.out.println("no.of words in string : "+count);
//		String name="devasena@123#";
//		for(int i=0;i<name.length();i++) {
//			char c=name.charAt(i);
//			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
//				count_v++;
//			}
//			else {
//				count_c++;
//			}
//		}
//		System.out.println("count of vowels : "+count_v);
//		System.out.println("count of consoanants : "+count_c);
//		String upper=name.toUpperCase();
//		System.out.println(upper);
//		String space=message.replace(" ","");
//		System.out.println(space);
//		String a=message.chars().filter(c->!Character.isWhitespace(c))
//				.mapToObj(c->String.valueOf((char) c)).collect(Collectors.joining());
//		System.out.println(a);
//		String cancatstr=name.concat(str);
//		System.out.println(cancatstr);
//		for(int i=0;i<name.length();i++) {
//			reverse+=name.charAt(i);
//			count++;
//		}
//		System.out.println("length of the word : "+count);
//		
//		for(int i=0;i<name.length();i++) {
//			System.out.println(name.charAt(i));
//		}
//		char j=name[1];
		
//		for(int i=0;i<name.length();i++)
//		{
//			char temp=name.charAt(i);
//			if(reverse.indexOf(temp)!=-1) {
//
//				System.out.println("duplicate character : "+temp);
//			}
//			else {
//				reverse += temp;
//			}
//		}
//		System.out.println(reverse);
		
		
//			String[] words=message.split(" ");
//			for(int j=0;j<words.length;j++)
//			{
//				for(int k=words[j].length()-1;k>=0;k--)
//				{
//					reverse +=words[j].charAt(k);
//				}
//				reverse+=" ";
//			}
//		
//		System.out.println(reverse);
//		
//		for(int i=0;i<name.length();i++) {
//			char c=name.charAt(i);
//			if(!((c>='a' && c<='z')||
//					(c>='A' && c<='Z')|| (c>='0' && c<='9')||c==' ')) {
//						count++;
//			}
//		}
//		System.out.println(count);
//		String digits="233434";
//		boolean isdigits=true;
//		for(int i=0;i<digits.length();i++) 
//		{
//			
//			char ch=digits.charAt(i);
//			if(ch>='0' && ch<='9')
//			{
//				isdigits=false;
//			}
//		}if(!isdigits) {
//			System.out.println("its only digits");
//		}else {
//			System.out.println("it's not digits");
//		}
		
		String s1="devasena";
//		String s2="devasena";
//		int[] count_a=new int[26];
//		if(s1.length()!=s2.length()) {
//			System.out.println("not anagram");
//		}
//		for(int i=0;i<s1.length();i++) {
//			count_a[s1.charAt(i)-'a']++;
//		}
//		for(int i=0;i<s2.length();i++) {
//			count_a[s2.charAt(i) - 'a']--;
//		}
//		boolean isanagram=true;
//		for(int i=0;i<26;i++) {
//			if(count_a[i] != 0) {
//				isanagram=false;
//				break;
//			}
			
//			
//		}if(isanagram) {
//			System.out.println("anagram");
//		}else {
//			System.out.println("not anagram");
//		}
		
//		for(int i=0;i<s1.length();i++) {
//			char temp=s1.charAt(i);
//			if(reverse.indexOf(temp)==-1) {
//				System.out.println(temp);
//				break;
//			}else {
//				reverse += temp;
//			}
//		}System.out.println(reverse);
		
		//count occurence of characters
		
//		for(int i=0;i<s1.length();i++) {
//			char ch=s1.charAt(i);
//			int count_char=0;
//			for(int j=0;j<s1.length();j++) {
//				if(ch==s1.charAt(j)) {
//					count_char++;
//					
//				}
//			}System.out.println(s1.charAt(i)+" "+count_char);

		//longest sub string
		String longest="";
//		for(int i=0;i<s1.length();i++) {
//			String temp="";
//			for(int j=i;j<s1.length();j++) {
//				char ch=s1.charAt(j);
//				if(temp.indexOf(ch)!=-1) {
//					break;
//				}
//				temp+=ch;
//				if(temp.length()>longest.length()) {
//					longest=temp;
//				}
//			}
//			
//	}System.out.println("longest string : "+longest);
//	System.out.println("length of long substring : "+longest.length());
		
//		permute(s1,"");
		
//		char[] c=s1.toCharArray();
//		String s=String.copyValueOf(c);
//		System.out.println(c);
//		System.out.println(s);
		//check lonest palindrome substring
//		for(int i=0;i<s1.length();i++) {
//			for(int j=i;j<s1.length();j++) {
//				String temp=s1.substring(i,j+1);
//				
//				if(isPalindrome(temp)) {
//					if(temp.length()>longest.length()) {
//						longest=temp;
//					}
//				}
//			}
//		}
		
		//find all substrings
		
//		for(int i=0;i<s1.length();i++) {
//			for(int j=i;j<s1.length()-1;j++) {
//				System.out.println(s1.substring(i,j+1));
//			}
//		}
		
		
//		String compress="aabcc";
//		int count=1;
//		for(int i=0;i<compress.length();i++)
//		{
//			
//				if(i<compress.length()-1 && compress.charAt(i)==compress.charAt(i+1))
//				{
//					count++;
//				}
//				else 
//				{
//					reverse +=compress.charAt(i)+""+count;
//					count=1;
//				}
//		}
//		System.out.println(reverse);
		
		
	}
}
