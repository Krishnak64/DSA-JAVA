import java.util.*;
public class UnionAndInteresection {
    public static void main(String[] args) {
        int [] arr = {7, 3, 9};
        int [] arr2 = {6, 3, 9, 6, 2, 4};

        HashSet<Integer> set = new HashSet<>();
        // *union*
        for(int i=0;i<arr.length;i++) {
            set.add(arr[i]);
        }
        for(int i=0;i<arr2.length;i++) {
            set.add(arr2[i]);
        }

        // printing elements of hashset
        System.out.println("Union of arr and arr2 is : ");
        Iterator il = set.iterator();
        while(il.hasNext()) {
            System.out.print(il.next() +" ");
        }
        System.err.println();

        System.err.println("Intersection elements are : ");

        // *intersection*

        set.clear();

        // adding arr elements to set
        for(int i=0;i<arr.length;i++) {
            set.add(arr[i]);
        }

        int count = 0;

        for(int i = 0; i<arr2.length;i++) {
            if(set.contains(arr2[i])) {
                count++;
                set.remove(arr2[i]); // important step
            }
        }

        System.err.println("No of Intersection elements are : " +count);
        
    }
}
