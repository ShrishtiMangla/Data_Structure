package binarySearchTree;

import java.util.LinkedList;
import java.util.Queue;

public class bfs {

        // Node class for the BST
        static class Node {
            int data;
            Node left, right;

            public Node(int data) {
                this.data = data;
                left = right = null;
            }
        }



    public static void breadth(Node root){
        if(root== null) {
            System.out.println("queue is empty");
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            Node curr = q.poll();
            System.out.println(curr.data);
            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right !=null){
                q.add(curr.right);
            }
        }
    }

    public static void main(String[] args) {
        Node n = new Node(10);
        n.left = new Node(5);
        n.left.left = new Node(2);
        n.left.right = new Node(4);
        n.right = new Node(1);
        n.right.left = new Node(7);
        n.right.right = new Node(9);

        System.out.println(n);
        breadth(n);

    }
}
