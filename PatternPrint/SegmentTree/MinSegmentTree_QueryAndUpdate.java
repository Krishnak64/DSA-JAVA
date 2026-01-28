public class MinSegmentTree_QueryAndUpdate {
    static int tree[];

    public static void initialization(int n) {
        tree = new int[4*n];
    }

    public static void buildTree(int i, int si, int sj, int arr[]) {
        if(si == sj) {
            tree[i] = arr[si];
            return;
        }

        int mid = si + (sj - si) / 2;
        buildTree(2*i+1, si, mid, arr); // left
        buildTree(2*i+2, mid+1, sj, arr);

        tree[i] = Math.min(tree[2*i+1], tree[2*i+2]);
    }


    // query for max
    public static int getMinUtil(int i, int si, int sj, int qi, int qj) {
        // case 1 = no overlap
        if(si > qj || sj < qi) { 
            return Integer.MAX_VALUE;
        } else if(si >= qi && sj <= qj) { // case 2 => complete overlap
            return tree[i];
        } else {
            int mid = (si + sj) / 2;
            int leftAns = getMinUtil(2*i+1, si, mid, qi, qj);
            int rightAns = getMinUtil(2*i+2, mid+1, sj, qi, qj);

            return Math.min(leftAns, rightAns);
        }
    }
    public static int getMin(int arr[], int qi, int qj) {
        int n = arr.length;
        return getMinUtil(0, 0, n-1, qi, qj);
    }
    // update value
    public static void updateUtil(int i, int si, int sj, int idx, int newVal) {
        if(idx < si || idx > sj) {
            return;
        }

        if(si == sj) {
            tree[i] = newVal;
        }
        
        if(si != sj) { // for non-leaf
            tree[i] = Math.min(tree[i], newVal);
            int mid = (si+sj)/2;
            updateUtil(2*i+1, si, mid, idx, newVal); // left
            updateUtil(2*i+2, mid+1, sj, idx, newVal); // right
        }
    }

    public static void update(int arr[], int idx, int newVal) { // O(log(n))
        arr[idx] = newVal;
        int n = arr.length;
        updateUtil(0, 0, n-1, idx, newVal);
    }
    public static void main(String [] args) {
        int arr[] = {6, 8, -1, 2, 17, 1, 3, 2, 4};
        int n = arr.length;

        initialization(n);
        buildTree(0, 0, n-1, arr);

        // for(int i=0; i<tree.length; i++) {
        //     System.out.print(tree[i]+" ");
        // }

        int min = getMin(arr, 2, 5);
        System.out.println(min);
        
        update(arr, 2, 20);

        min = getMin(arr, 2, 5);
        System.out.println(min); // 20

    }
}
