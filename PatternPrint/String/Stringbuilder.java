public class Stringbuilder{
  public static void main(String[] args) {
      StringBuilder sb = new StringBuilder("a");
      for(char ch='a';ch<='z';ch++){
        sb.append(ch);
      }
      System.out.println(sb);  // tc --- o(26)
  }
}