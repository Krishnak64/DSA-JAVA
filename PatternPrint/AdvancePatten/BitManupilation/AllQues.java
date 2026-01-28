public class AllQues{
  public static void oddOrEven(int n){
    int bitMask = 1;
    if((n & bitMask) == 0){
      System.out.println("Even");
    }
    else{
      System.out.println("Odd");
    }
  }

  public static int getIthBit(int n, int i){
     int bitMask = 1 << i;
     if((n & bitMask) == 0){
       return 0;
     } 
     else {
      return 1;
     }
  }

  // Set the ith bit
  static int setIthBit(int n, int i){ // or with the ith bit
    int bitMask = 1 << i;
    return (n | bitMask);
  }

 static int clearIthBit(int n,int i){
   int bitMask = ~(1 << i); // 1's complement of ith bits
   return (n & bitMask); // clear the ith bit
 }
  public static int clearIBitsinRange(int n, int i ,int j){
    int a = ((~0)<<(j+1)); 
    int b = (1<<i) - 1;
    int bitMask = a | b;
    return n & bitMask;
  }

 public static int updateIBitsinRange(int n, int i, int newBits){
    n =clearIthBit(n, i);
    int bitMask = newBits << i;
    return n | bitMask;
 }

  static int clearLastIthBit(int n, int i){
     int bitMask = (~0) << i;
     return n & bitMask;
  }

  static boolean isPowerOfTwo(int n){
    return (n & (n-1)) == 0;
  }

  // count set bits --- Google
  public static int countSetBits(int n){
    int count = 0;
    while(n > 0){
      if((n & 1) == 1){
        count++;
      }
      n = n >> 1; //right shift
    }
    return count;
  }

  // fast exponentiation
  public static int fastExponentiation(int a, int n){
    int ans = 1;
    while(n > 0){
      if((n & 1) == 1){ //  checking if the last bit is set
        ans = ans * a;
        }
        a = a * a; // squaring the base
        n = n >> 1; // right shift
    }
    return ans;
  }
  public static void main(String[] args) {
      oddOrEven(11);
      oddOrEven(10);
      System.out.println(getIthBit(10, 2)); // 0
      System.out.println(setIthBit(10, 2)); // 1
      System.out.println(clearIBitsinRange(10, 2, 4)); 
      System.out.println(updateIBitsinRange(10, 2, 1));
      System.out.println(clearLastIthBit(15, 2)); // 0
      System.out.println(isPowerOfTwo(16)); // true
      System.out.println(countSetBits(15)); // 4
      System.out.println(fastExponentiation(3,5));// 243
  }
}