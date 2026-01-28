public class LetterToUppercase{
  static String toUppercase(String str){
    StringBuilder sb = new StringBuilder("");
    char ch = Character.toUpperCase(str.charAt(0));
    sb.append(ch);
    for(int i=1;i<str.length();i++){
      if(str.charAt(i) == ' ' && str.length() - 1> i){
        sb.append(str.charAt(i));
        i++;
        sb.append(Character.toUpperCase(str.charAt(i)));
      } else {
        sb.append(str.charAt(i));
      }
    }
    return sb.toString(); // sb.toString() is used to convert StringBuilder to String
  }
  public static void main(String[] args) {
    String str = "hi, i am a java developer";   
    String result = toUppercase(str);
    System.out.println(result); // tc --- o(n)
  }
}