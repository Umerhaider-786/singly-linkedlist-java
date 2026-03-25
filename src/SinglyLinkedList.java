public class SinglyLinkedList<E> {

    //---------------- nested Node class ----------------
    private static class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E element, Node<E> next) {
            this.element = element;
            this.next = next;
        }

        public E getElement() {
            return element;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }

        public void setElement(E element) {
            this.element = element;
        }
    }
    //---------------- end of nested Node class ----------------

    private Node<E> head = null; // head node of the list
    private Node<E> tail = null; // last node of the list
    private int size = 0;        // size of the list

    public SinglyLinkedList() {}

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(E e) {
        head = new Node<>(e, head);
        if (size == 0) {
            tail = head;
        }
        size++;
    }

    public void addLast(E e) {
        Node<E> newNode = new Node<>(e, null);
        if (isEmpty()) {
            head = newNode;
        } else {
            tail.setNext(newNode);
        }
        tail = newNode;
        size++;
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        E answer = head.getElement();
        head = head.getNext();
        size--;
        if (size == 0) {
            tail = null;
        }
        return answer;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        Node<E> walk = head;
        while (walk != null) {
            sb.append(walk.getElement());
            if (walk.getNext() != null) sb.append(", ");
            walk = walk.getNext();
        }
        sb.append(")");
        return sb.toString();
    }

    /**
     * Swaps the elements of two nodes at the specified indices.
     * @param node1Index Index of the first node (1-based).
     * @param node2Index Index of the second node (1-based).
     */
    public void swapNodes(int node1Index, int node2Index) {
        if (node1Index < 1 || node2Index < 1 || node1Index > size || node2Index > size) {
            throw new IllegalArgumentException("Indices are out of bounds");
        }
        if (node1Index == node2Index) {
            return; // No need to swap if indices are the same
        }

        Node<E> node1 = null, node2 = null, current = head;
        int currentIndex = 1;

        // Traverse to find the nodes at the specified indices
        while (current != null) {
            if (currentIndex == node1Index) {
                node1 = current;
            }
            if (currentIndex == node2Index) {
                node2 = current;
            }
            current = current.getNext();
            currentIndex++;
        }

        // Swap the elements of the two nodes
        if (node1 != null && node2 != null) {
            E temp = node1.getElement();
            node1.setElement(node2.getElement());
            node2.setElement(temp);
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.addLast(50);

        System.out.println("Before swapping: " + list);
        list.swapNodes(2, 4);
        System.out.println("After swapping nodes at indices 2 and 4: " + list);

        list.swapNodes(1, 5);
        System.out.println("After swapping nodes at indices 1 and 5: " + list);

        list.swapNodes(3, 3);
        System.out.println("After swapping nodes at indices 3 and 3 (no change): " + list);
    }
}
