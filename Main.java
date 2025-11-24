import java.util.*;

class Node {
    int key;
    Node left, right;

    Node(int key) {
        this.key = key;
        left = right = null;
    }
}

class BST {
    Node root;

    BST() {
        root = null;
    }

    void insert(int key) {
        root = insertRec(root, key);
    }

    Node insertRec(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }
        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);
        // Ignorar duplicados
        return root;
    }

    List<Integer> searchPath(int key) {
        List<Integer> path = new ArrayList<>();
        searchRec(root, key, path);
        return path;
    }

    boolean searchRec(Node root, int key, List<Integer> path) {
        if (root == null)
            return false;
        path.add(root.key);
        if (root.key == key)
            return true;
        if (key < root.key)
            return searchRec(root.left, key, path);
        else
            return searchRec(root.right, key, path);
    }

    void delete(int key) {
        root = deleteRec(root, key);
    }

    Node deleteRec(Node root, int key) {
        if (root == null)
            return root;
        if (key < root.key)
            root.left = deleteRec(root.left, key);
        else if (key > root.key)
            root.right = deleteRec(root.right, key);
        else {
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;
            root.key = minValue(root.right);
            root.right = deleteRec(root.right, root.key);
        }
        return root;
    }

    int minValue(Node root) {
        int minv = root.key;
        while (root.left != null) {
            minv = root.left.key;
            root = root.left;
        }
        return minv;
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }
}

class NodeChar {
    char key;
    NodeChar left, right;

    NodeChar(char key) {
        this.key = key;
        left = right = null;
    }
}

class BSTChar {
    NodeChar root;

    BSTChar() {
        root = null;
    }

    void insert(char key) {
        root = insertRec(root, key);
    }

    NodeChar insertRec(NodeChar root, char key) {
        if (root == null) {
            root = new NodeChar(key);
            return root;
        }
        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);
        return root;
    }

    List<Character> searchPath(char key) {
        List<Character> path = new ArrayList<>();
        searchRec(root, key, path);
        return path;
    }

    boolean searchRec(NodeChar root, char key, List<Character> path) {
        if (root == null)
            return false;
        path.add(root.key);
        if (root.key == key)
            return true;
        if (key < root.key)
            return searchRec(root.left, key, path);
        else
            return searchRec(root.right, key, path);
    }

    @SuppressWarnings("unused")
    void delete(char key) {
        root = deleteRec(root, key);
    }

    NodeChar deleteRec(NodeChar root, char key) {
        if (root == null)
            return root;
        if (key < root.key)
            root.left = deleteRec(root.left, key);
        else if (key > root.key)
            root.right = deleteRec(root.right, key);
        else {
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;
            root.key = minValue(root.right);
            root.right = deleteRec(root.right, root.key);
        }
        return root;
    }

    char minValue(NodeChar root) {
        char minv = root.key;
        while (root.left != null) {
            minv = root.left.key;
            root = root.left;
        }
        return minv;
    }

    void inorder(NodeChar root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Árbol A
        BST treeA = new BST();
        int[] keysA = { 10, 43, 24, -10, 54, 0, 23, 82, 43 };
        for (int key : keysA) {
            treeA.insert(key);
        }
        System.out.println("Árbol A construido. Inorder:");
        treeA.inorder(treeA.root);
        System.out.println();

        // Búsquedas para A
        int[] searchA = { 22, 0, 24, 23 };
        for (int key : searchA) {
            List<Integer> path = treeA.searchPath(key);
            boolean found = path.size() > 0 && path.get(path.size() - 1) == key;
            System.out.println(
                    "Buscar " + key + ": " + (found ? "Encontrado" : "No encontrado") + ". Recorrido: " + path);
        }

        // Agregar a A
        int[] addA = { -5, -3, 22, 44 };
        for (int key : addA) {
            treeA.insert(key);
        }
        System.out.println("Después de agregar a A. Inorder:");
        treeA.inorder(treeA.root);
        System.out.println();

        // Eliminar de A
        int[] delA = { 10, 54, 82 };
        for (int key : delA) {
            treeA.delete(key);
        }
        System.out.println("Después de eliminar de A. Inorder:");
        treeA.inorder(treeA.root);
        System.out.println();

        // Árbol B
        BST treeB = new BST();
        int[] keysB = { 32, 67, 43, 25, 52, 56, 78, 64, 23, 67 };
        for (int key : keysB) {
            treeB.insert(key);
        }
        System.out.println("Árbol B construido. Inorder:");
        treeB.inorder(treeB.root);
        System.out.println();

        // Búsquedas para B
        int[] searchB = { 23, 24, 25 };
        for (int key : searchB) {
            List<Integer> path = treeB.searchPath(key);
            boolean found = path.size() > 0 && path.get(path.size() - 1) == key;
            System.out.println(
                    "Buscar " + key + ": " + (found ? "Encontrado" : "No encontrado") + ". Recorrido: " + path);
        }

        // Agregar a B
        int[] addB = { 24, 26, 27 };
        for (int key : addB) {
            treeB.insert(key);
        }
        System.out.println("Después de agregar a B. Inorder:");
        treeB.inorder(treeB.root);
        System.out.println();

        // Árbol C
        BSTChar treeC = new BSTChar();
        char[] keysC = { 'A', 'Y', 'E', 'F', 'G', 'X', 'W', 'U', 'Z', 'R', 'B' };
        for (char key : keysC) {
            treeC.insert(key);
        }
        System.out.println("Árbol C construido. Inorder:");
        treeC.inorder(treeC.root);
        System.out.println();

        // Búsquedas para C
        char[] searchC = { 'U', 'V', 'W' };
        for (char key : searchC) {
            List<Character> path = treeC.searchPath(key);
            boolean found = path.size() > 0 && path.get(path.size() - 1) == key;
            System.out.println(
                    "Buscar " + key + ": " + (found ? "Encontrado" : "No encontrado") + ". Recorrido: " + path);
        }

        // Agregar a C
        char[] addC = { 'L', 'M', 'N', 'O' };
        for (char key : addC) {
            treeC.insert(key);
        }
        System.out.println("Después de agregar a C. Inorder:");
        treeC.inorder(treeC.root);
        System.out.println();
    }
}
