
import java.util.ArrayList;

public class BasicHeap {

    //Implementing using Arrayalist 

    // creating MinHeap
    static class Heap{

        ArrayList<Integer> arr = new ArrayList<>();

        // Insertion
        public void add(int data) { // T.C -- log(n)
            // add at last idx
            arr.add(data);

            int x = arr.size()-1; // x is child idx
            int par = (x-1)/2; //par idx

            while(arr.get(x) < arr.get(par)) { //T.C  O(log(n))    // change condition then it become max
                // swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par)); // change x with par value
                arr.set(par, temp); // change par with temp(child)

                //updating child(x) and par
                x = par;
                par = (x - 1) / 2;
            }
        }

        // Peek -- it is my first element of arrayList
        public int peek(){
            return arr.get(0);
        }

        // Deleting element

        // heapify means correcting the tree 
        // min heapify
        private void heapify(int i){ //T.C -- O(log(n))
            int left = 2*i + 1;
            int right = 2*i + 2;
            int minIdx = i; // hum assume karte ha ki root ka index hi minIdx ha  

            if(left < arr.size() && arr.get(minIdx) > arr.get(left)) { // change condition then it become max
                minIdx = left;
            }

            if(right < arr.size() && arr.get(minIdx) > arr.get(right)) { // change condition then it become max
                minIdx = right;
            }

            if(minIdx != i){ //  minInd change karta ha to ye sab karo 
              // swap -- swap root with the value of minIndx 
              int temp = arr.get(i); // root
              arr.set(i, arr.get(minIdx)); 
              arr.set(minIdx,temp);

              // ho sakta ha ki upar wale ki vaja se niche wala node kharab ho gaya ho to hum recursion karenge
              heapify(minIdx);
            }
        }

        public int remove(){//T.C -- O(log(n))
           int data = arr.get(0); // element to be deleted

           // step1 - swap first & last idx value
           int temp = arr.get(0);
           arr.set(0, arr.get(arr.size()-1)); // storing last idx value at 0
           arr.set(arr.size()-1, temp); // storing first idx value at last idx

           // step2 - delete last element
           arr.remove(arr.size() - 1);

           // sep3 - heapify(fixing the heap or sahi karna heap ko)
           heapify(0); // parameter is root
           return data;
        }

        // isEmpty
        public boolean isEmpty(){
            return arr.size() == 0;
        }  
    }
    public static void main(String[] args) {
        Heap pq = new Heap();
        pq.add(3);
        pq.add(4);
        pq.add(1);
        pq.add(5);

        while(!pq.isEmpty()){ // heap sort -- T.C O(nlog(n ))
          System.out.println(pq.peek());
          pq.remove();

        }
    }
}
