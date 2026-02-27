/*
Question 4: Range Performance Monitor (Segment Tree)

Support:
1) update(index, value)
2) queryMax(left, right)

Both operations must run in O(log N).
*/

class SegmentTree {
    private int[] tree;
    private int n;

    public SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    private void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
            return;
        }
        int mid = (start + end) / 2;
        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);
        tree[node] = Math.max(tree[2 * node + 1], tree[2 * node + 2]);
    }

    public void update(int idx, int val) {
        updateUtil(0, 0, n - 1, idx, val);
    }

    private void updateUtil(int node, int start, int end, int idx, int val) {
        if (start == end) {
            tree[node] = val;
            return;
        }
        int mid = (start + end) / 2;
        if (idx <= mid)
            updateUtil(2 * node + 1, start, mid, idx, val);
        else
            updateUtil(2 * node + 2, mid + 1, end, idx, val);
        tree[node] = Math.max(tree[2 * node + 1], tree[2 * node + 2]);
    }

    public int queryMax(int left, int right) {
        return queryUtil(0, 0, n - 1, left, right);
    }

    private int queryUtil(int node, int start, int end, int left, int right) {
        if (right < start || left > end) return Integer.MIN_VALUE;
        if (left <= start && end <= right) return tree[node];
        int mid = (start + end) / 2;
        int p1 = queryUtil(2 * node + 1, start, mid, left, right);
        int p2 = queryUtil(2 * node + 2, mid + 1, end, left, right);
        return Math.max(p1, p2);
    }
}
