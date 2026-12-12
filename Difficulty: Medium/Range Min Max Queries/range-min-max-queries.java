class Solution {
    int segTreeMax[];
    int segTreeMin[];
    int n;

    public void builtSeg(int i, int l, int r, int arr[]) {
        if (l == r) {
            segTreeMax[i] = arr[l];
            segTreeMin[i] = arr[l];
            return;
        }

        int mid = (l + r) / 2;

        builtSeg(2*i+1, l, mid, arr);
        builtSeg(2*i+2, mid+1, r, arr);

        segTreeMax[i] = Math.max(segTreeMax[2*i+1],
                                 segTreeMax[2*i+2]);

        segTreeMin[i] = Math.min(segTreeMin[2*i+1],
                                 segTreeMin[2*i+2]);
    }

    public void update(int i,int l,int r,int idx, int val, int arr[]) {
        if(l==r){
            arr[idx]=val;
            segTreeMax[i]=val;
            segTreeMin[i]=val;
            return;
        }
        int mid=(l+r)/2;
        
        if(idx<=mid){
            update(2*i+1,l,mid,idx,val,arr);
        }
        else{
            update(2*i+2,mid+1,r,idx,val,arr);
        }
        segTreeMin[i] = Math.min(segTreeMin[2*i+1],
                                     segTreeMin[2*i+2]);

        segTreeMax[i] = Math.max(segTreeMax[2*i+1],
                                     segTreeMax[2*i+2]);
    }

    public int queryMin(int st, int ed, int i, int l, int r, int arr[]) {
        if (l > ed || r < st) {
            return Integer.MAX_VALUE;
        }

        if (l >= st && r <= ed) {
            return segTreeMin[i];
        }

        int mid = (l + r) / 2;

        int left = queryMin(st, ed, 2*i+1, l, mid, arr);
        int right = queryMin(st, ed, 2*i+2, mid+1, r, arr);

        return Math.min(left, right);
    }

    public int queryMax(int st, int ed, int i, int l, int r, int arr[]) {
        if (l > ed || r < st) {
            return Integer.MIN_VALUE;
        }

        if (l >= st && r <= ed) {
            return segTreeMax[i];
        }

        int mid = (l + r) / 2;

        int left = queryMax(st, ed, 2*i+1, l, mid, arr);
        int right = queryMax(st, ed, 2*i+2, mid+1, r, arr);

        return Math.max(left, right);
    }

    public ArrayList<ArrayList<Integer>> rangeMinMaxQueries(
            int[] arr, int[][] queries) {

        n = arr.length;

        segTreeMin = new int[4*n];
        segTreeMax = new int[4*n];

        builtSeg(0, 0, n-1, arr);

        ArrayList<ArrayList<Integer>> res = new ArrayList<>();

        for (int q[] : queries) {
            int type = q[0];

            if (type == 1) {
                int st = q[1];
                int ed = q[2];

                ArrayList<Integer> temp = new ArrayList<>();

                temp.add(queryMin(st, ed, 0, 0, n-1, arr));
                temp.add(queryMax(st, ed, 0, 0, n-1, arr));

                res.add(temp);
            } else {
                int idx = q[1];
                int val = q[2];

                update(0, 0, n-1, idx, val, arr);
            }
        }

        return res;
    }
}