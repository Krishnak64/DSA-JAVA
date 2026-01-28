public class palindrom{
  // 2nd Approach
  static boolean isPalindrom(String str){
     int n = str.length();
    
    for(int i=0;i<str.length()/2;i++){
       if(str.charAt(i) != str.charAt(n-i-1)){
            // not a palindrom
            return false;
       }
    }
    return true;
  }
  public static void main(String[] args){
    String str = "madam";
    String rev = "";
    // 1st Approach
    for(int i=str.length()-1;i>=0;i--){
      rev = rev + str.charAt(i);
    }
    if(str.equals(rev)){
      System.out.println("String is palindrom");
    }else{
        System.out.println("String is not palindrom");
    }
    // 2nd Approach
    System.out.println(isPalindrom(str));
  }
}