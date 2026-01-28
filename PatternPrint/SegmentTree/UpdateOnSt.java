public class UpdateOnSt {
    static int tree[];

    public static void initialization(int n) {
        tree = new int[4*n];
    }

    public static int buildSt(int arr[], int i, int start, int end) { // i is segment tree idx
        if(start == end) {
            tree[i] = arr[start]; 
            return arr[start];
        }

        int mid = (start + end) / 2;
        buildSt(arr, 2*i+1, start, mid); // left subtree - 2*i+1
        buildSt(arr, 2*i+2, mid + 1, end); // right subtree - 2*i+2
        tree[i] = tree[2*i+1] + tree[2*i+2]; // storing value in tree[]

        return tree[i];
    }

    // querie 
    // O(log(n))
    public static int getSumUtil(int i, int si, int sj, int qi,int qj) {
        if(qj < si || qi > sj) { // non overlapping
           return 0;
        } else if(si >= qi && sj <= qj) { // complete overlap
            return tree[i];
        } else { // partial overlap
            int mid = (si + sj) / 2;
            int left =  getSumUtil(2*i+1, si, mid, qi, qj);
            int right = getSumUtil(2*i+2, mid+1, sj, qi, qj);

            return left + right;
        }
    }

   static int getSum(int arr[] ,int qi, int qj) {
    int n = arr.length;
    return getSumUtil(0, 0, n-1, qi, qj);
   }

    // update value
    // O(log(n))
    public static void updateUtil(int i, int si, int sj, int idx, int diff) {
        if(idx >= sj || idx <=  si) {// doesn't lie in the range(no-overlapping)
             return;
        }

        tree[i] += diff;
        if(si != sj) { // non-leaf
           int mid = (si + sj) / 2;
           updateUtil(2*i+1, si, mid, idx, diff); // left
           updateUtil(2*i+2, mid, sj, idx, diff); // right
        }
    }
    public static void update(int arr[], int idx, int newVal) {
        int n = arr.length;
        int diff = newVal - arr[idx];
        arr[idx] = newVal;

        updateUtil(0, 0, n-1, idx, diff); // segment tree update
    }

    public static void main(String [] args) {
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8};
        int n = arr.length;

        initialization(n);

        buildSt(arr, 0, 0, n-1);

        System.out.println("before update");
        System.out.println(getSum(arr, 2, 5));
        update(arr, 2, 2);
        System.out.println("after update");
        System.out.println(getSum(arr, 2, 5));
    }
}
