import java.util.*;

class Heap { // Implement a Min-Heap
    private ArrayList<Integer> tree;

    public Heap() {
        tree = new ArrayList<>();
    }

    // O(log N) - Insert element into heap
    public void add(int val) {
        tree.add(val);
        upheapify(tree.size() - 1);
    }

    private void upheapify(int idx) {
        if (idx == 0) return;

        int parent = (idx - 1) / 2;
        if (tree.get(idx) < tree.get(parent)) {
            Collections.swap(tree, idx, parent);
            upheapify(parent);
        }
    }

    // O(1) - Get the minimum element
    public Integer peek() {
        return tree.isEmpty() ? null : tree.get(0);
    }

    // O(log N) - Remove and return the minimum element
    public Integer remove() {
        if (tree.isEmpty()) return null;

        Collections.swap(tree, 0, tree.size() - 1);
        int min = tree.remove(tree.size() - 1);
        downheapify(0);
        return min;
    }

    private void downheapify(int idx) {
        int min = idx;
        int left = 2 * idx + 1;
        int right = 2 * idx + 2;

        if (left < tree.size() && tree.get(left) < tree.get(min)) {
            min = left;
        }
        if (right < tree.size() && tree.get(right) < tree.get(min)) {
            min = right;
        }

        if (min != idx) {
            Collections.swap(tree, idx, min);
            downheapify(min);
        }
    }

    public List<Integer> getHeap() {
        return tree;
    }
    public static void main(String[] args) {
        Heap pq = new Heap();

        pq.add(50);
        pq.add(70);
        pq.add(60);
        pq.add(55);
        pq.add(65);
        pq.add(45);
        pq.add(48);
        pq.add(30);

        System.out.println("Heap Structure: " + pq.getHeap());

        System.out.print("Sorted Output (Heap Removal): ");
        while (!pq.getHeap().isEmpty()) {
            System.out.print(pq.remove() + " ");
        }
    }
}
