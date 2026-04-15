public class IterativeBST {
    
    static class Node {
        int key;
        Node left, right;
        
        public Node(int item) {
            key = item;
            left = right = null;
        }
    }

    Node root;

    public Node treeSearch(int targetKey) {
        Node current = root;
        
        // Keep digging until we find it or hit the bottom
        while (current != null) {
            if (targetKey == current.key) {
                return current;
            } else if (targetKey < current.key) {
                current = current.left; // Go down the left branch
            } else {
                current = current.right; // Go down the right branch
            }
        }
        
        return null; // Not in the tree
    }

    public void insert(int key) {
        root = insertRec(root, key);
    }

    private Node insertRec(Node root, int key) {
        if (root == null) {
            return new Node(key);
        }
        if (key < root.key) {
            root.left = insertRec(root.left, key);
        } else if (key > root.key) {
            root.right = insertRec(root.right, key);
        }
        return root;
    }

    // Testing the logic
    public static void main(String[] args) {
        IterativeBST tree = new IterativeBST();
        
        // Toss some random numbers into the tree
        int[] nums = {50, 30, 20, 40, 70, 60, 80};
        for (int n : nums) {
            tree.insert(n);
        }

        System.out.println("--- Testing Iterative BST Search ---");
        
        // Test 1: Searching for a number we know is there
        Node foundNode = tree.treeSearch(60);
        if (foundNode != null) {
            System.out.println("Success: Found key " + foundNode.key);
        } else {
            System.out.println("Fail: Key not found.");
        }

        // Test 2: Searching for a number that isn't there
        Node missingNode = tree.treeSearch(99);
        if (missingNode == null) {
            System.out.println("Success: Key 99 correctly identified as missing.");
        }
    }
}