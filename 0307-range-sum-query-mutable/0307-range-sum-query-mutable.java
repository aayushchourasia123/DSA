class NumArray {
    int n;
    int segTree[];

    void builtSegTree(int i,int l,int r,int nums[]){
        if(l==r){
            segTree[i]=nums[r];
            return;
        }
        int mid=(l+r)/2;
        builtSegTree(2*i+1,l,mid,nums);
        builtSegTree(2*i+2,mid+1,r,nums);
        segTree[i]=segTree[2*i+1]+segTree[2*i+2];
    }
    void updateSegTree(int idx,int val,int i,int l,int r){
        if(l==r){
            segTree[i]=val;
            return;
        }
        int mid=(l+r)/2;
        if(idx<=mid){
            updateSegTree(idx,val,2*i+1,l,mid);
        }
        else{
            updateSegTree(idx,val,2*i+2,mid+1,r);
        }
        segTree[i]=segTree[2*i+1]+segTree[2*i+2];
    }
    int query(int st,int ed,int i,int l,int r){
        if(r<st || l>ed) return 0; //out of bound

        if(l>=st && r<=ed) return segTree[i];

        int mid=(l+r)/2;

        return query(st,ed,2*i+1,l,mid)+query(st,ed,2*i+2,mid+1,r);

    }
    public NumArray(int[] nums) {
        n=nums.length;
        segTree=new int[n*4];
        builtSegTree(0,0,n-1,nums);
    }
    
    public void update(int index, int val) {
        updateSegTree(index,val,0,0,n-1);
    }
    
    public int sumRange(int left, int right) {
        return query(left,right,0,0,n-1);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */