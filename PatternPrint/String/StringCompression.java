public class StringCompression{
  //1 st approach
  public static String toCompressString(String str){
    String ans = "" + str.charAt(0);
    int count = 1;
    for(int i=1;i<str.length();i++){
       char prev = str.charAt(i-1);
       char curr = str.charAt(i);
       if(prev == curr){
          count++;
       } else{
       ans +=count;
       count = 1;
       ans += curr;
      }
    }
    ans += count;       
    return ans;
  }

  //2ND APPROACH
  public static String compress(String str){
    String newStr = "";
    for(int i=0;i<str.length();i++){
      Integer count = 1;
      while(i<str.length() - 1  && str.charAt(i) == str.charAt(i+1)){
        count++;
        i++;
      }
      newStr += str.charAt(i);
      if(count > 0){
        newStr += count.toString();
      }
    }
    return newStr;
  }
  public static void main(String[] args) {
      String str = "aaabbccccdd";
      System.out.println(toCompressString(str)); // tc --- o(n)
      System.out.println(compress(str)); // tc --- o(n)
  }
}