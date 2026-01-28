import java.util.Arrays;
public class Anagram{
  //1st approch
  public static boolean anagram(String str1,String str2){
    // check if the length of both strings is equal
    if(str1.length() != str2.length()){
      System.out.println("Not Anagram");
      return false;
    }

    int count = 0;
    for(int i=0;i<str1.length();i++){
       char ch = str1.charAt(i);
       for(int j=0;j<str2.length();j++){
        if(ch == str2.charAt(j)){
          count++;
        }
       }
    }
    if(str2.length() == count){
      System.out.println("String is Anagram");
    }
    return true;
  }

  public static void main(String[] args) {
      String str1 = "race";
      String str2 = "care";
      // converting string to loweercase. why? so that we don't have to check separately for uppercase and lowercase
      str1 = str1.toLowerCase();
      str2 = str2.toLowerCase();
          System.out.println(anagram(str1,str2));

      // 2nd approch
      if(str1.length() == str2.length()){
        //convert strings into char array
        char[] str1charArray = str1.toCharArray();
        char[] str2charArray = str2.toCharArray();
        //sort the char array
        Arrays.sort(str1charArray);
        Arrays.sort(str2charArray);
        //if the sorted char arrays are same or identical then the strings are anagrams
        boolean result = Arrays.equals(str1charArray,str2charArray);
        if(result){
          System.out.println("String is Anagram");
        } else if(!result) {
          System.out.println("String is not Anagram");
        } else {
          // case when length is not equal
          System.out.println("Not Anagram");
        }
      }    
  }
}