import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

/*
Problem :Depth-First-Search
Problem Name : Path Sum II
LEETCODE # : 113
Difficulty : Medium
Topic : Backtracking | Tree | Depth-First Search | Binary Tree

Time Complexity  : O(n)
Space Complexity : O(1) 
*/
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> al = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        if (root == null) 
            return al;
        
        searchTarget(root, targetSum, root.val, al, path);

        return al;
    }
    
    private static void searchTarget(TreeNode root, int targetSum, int current, List<List<Integer>> al, List<Integer> path){
        
a        path.add(root.val);
        if(root.left == null && root.right == null){
            if(current == targetSum)
                al.add(new ArrayList<>(path)); 
        }

        if(root.left != null){
            searchTarget(root.left, targetSum, current + root.left.val, al, path);
            path.remove(path.size() - 1);
        }

        if(root.right != null){
            searchTarget(root.right, targetSum, current + root.right.val, al, path);
            path.remove(path.size() - 1);
        }
    }
        
}