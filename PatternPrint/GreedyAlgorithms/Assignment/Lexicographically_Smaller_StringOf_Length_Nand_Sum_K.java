import java.util.*;

public class Lexicographically_Smaller_StringOf_Length_Nand_Sum_K {
    public static String getSmallestString(int n, int k){
        char [] res = new char[n];
        Arrays.fill(res, 'a'); // filling the whole array with 'a' only
        k = k - n; // after filling the array(res) with 'a'  then value of k is decrease by the no of 'a' fill in the array

        while(k > 0){
            if(k >= 25){
                res[n-1] = (char) (res[n-1] + 25) ; // res[n-1] means last element 'a' which is replace by 'z' when we add 25
                k = k - 25; // after adding 'z' we decrease the value by 25
            }
            else {
                res[n-1] = (char) (res[n-1] + k); // it's means k < 25 and we add directly another element other then n
                k = 0; // k ki value 25 se kam ha to koi or character add hoga ohter then 'z'
            }
            n = n - 1;
        }
        
        return String.valueOf(res); // converting char array into string
    }
    public static void main(String [] args){
        int n = 5, k = 73;
        System.out.println("Our Smaller String is : " + getSmallestString(n, k));
    }
}
