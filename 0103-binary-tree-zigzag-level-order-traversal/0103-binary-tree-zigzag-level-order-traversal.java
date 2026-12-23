class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }

        Deque<TreeNode> dq = new ArrayDeque<>();
        dq.addLast(root);
        boolean leftToRight = true;

        while (!dq.isEmpty()) {
            int size = dq.size();
            List<Integer> temp = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                if (leftToRight) {
                    // Pop from front, push children to back (left then right)
                    TreeNode curr = dq.pollFirst();
                    temp.add(curr.val);

                    if (curr.left != null) {
                        dq.addLast(curr.left);
                    }
                    if (curr.right != null) {
                        dq.addLast(curr.right);
                    }
                } else {
                    // Pop from back, push children to front (right then left)
                    TreeNode curr = dq.pollLast();
                    temp.add(curr.val);

                    if (curr.right != null) {
                        dq.addFirst(curr.right);
                    }
                    if (curr.left != null) {
                        dq.addFirst(curr.left);
                    }
                }
            }

            ans.add(temp);
            leftToRight = !leftToRight; // Flip direction for next level
        }

        return ans;
    }
}
