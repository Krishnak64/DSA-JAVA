import java.util.*;
public class ImplementationOfHashMap {

    //implementation code
    static class HashMap<K,V> { // generic class
        private class Node{
            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n;//n
        private int N;
        private LinkedList<Node> buckets[]; // N = buckets.length , it is a array of LinkedList

        @SuppressWarnings("unchecked")
        public HashMap() { // constructer of main class 
            this.N = 4 ;
            this.buckets = new LinkedList[4]; // initial size of buckets array is 4 and empty array is created
            for(int i=0;i<4;i++) {
                this.buckets[i] = new LinkedList<>(); // creating empty LinkedList on each array index
            }
        }


        private int hashFuncton(K key) {
            int hc = key.hashCode(); // hashCode it is a unique function for generating code 
            return Math.abs(hc) % N; // it is use to get index and dividing it by N 
        }

        private int SearchInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi];
            int di = 0;

            for(int i = 0; i < ll.size(); i++) {
                Node node = ll.get(i);
                if(node.key ==key) {
                    return di;
                }
                di++;
            }
            return -1;
        }

        @SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node> oldBucket[] = buckets;
            buckets = new LinkedList[N*2];
            N = 2*N;
            // initialization process
            for(int i=0; i<buckets.length;i++) {
                buckets[i] = new LinkedList<>(); // filling buckets each idx empty LinkedList
            }

            // taking node from old bucket and adding it into new buckets
            for(int i=0;i<oldBucket.length;i++) {
                LinkedList<Node> ll = oldBucket[i];
                for(int j=0;j < ll.size();j++) { // this code for traversing each linkedlist
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }
        @SuppressWarnings("unchecked")
        private void put(K key, V value) {
            int bi = hashFuncton(key); //hashFunction return  buckets idx (0 to size - 1)
            int di = SearchInLL(key,bi); // di is data idx , if hashKey is present then update it by incoming hashKey and if not present then return -1

            if(di != -1) { // updating key value pair
                Node node = buckets[bi].get(di);
                node.value = value; // update value
            } else { // adding new key value pair
                buckets[bi].add(new Node(key, value));
                n++;
            }

 
            double lembda = (double)n / N;

            if(lembda == 2.0 ) { // 2.0  is threshold value
              rehash();
            }
        }


        public boolean cotainsKey(K key) {
            int bi = hashFuncton(key); 
            int di = SearchInLL(key,bi); 
            if(di != -1) { 
               return true;
            } else {
               return false;
            }
        }

        public V remove(K key) {
            int bi = hashFuncton(key); 
            int di = SearchInLL(key,bi); 
            if(di != -1) { 
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            } else { 
                return null;
            }
        }

        public V get(K key) {
            int bi = hashFuncton(key); 
            int di = SearchInLL(key,bi);

            if(di != -1) { 
                Node node = buckets[bi].get(di);
                return node.value;
            } else { 
                return null;
            }
        }

        
        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();

            for(int i=0;  i<buckets.length;i++) {
                LinkedList<Node> ll = buckets[i]; // it contains multiple nodes at a buckets idx
                for (Node node : ll) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty() {
            return n == 0 ;
        }
    }

    public static void main(String[] args) {
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("India" , 100);
        hm.put("China" , 150); 
        hm.put("US" , 50);
        hm.put("Nepal" , 5);
        
        ArrayList<String> keys = hm.keySet();
        for (String key : keys) {
            System.out.println(key);
        } 

        System.out.println(hm.get("India"));
        System.out.println(hm.remove("India"));
    }
}
