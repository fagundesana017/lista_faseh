package br.edu.faseh.lista;
public class FasehList<T> {
    // Hold the reference to the first node of this List.
    private Node<T> firstNode;
    private Node<T> lastNode;
    private int totalElements;

    public void insertAtBeginning(T value) {
        Node<T> newNode = new Node<>(value);

        if (totalElements == 0) {
            firstNode = newNode;
            lastNode = newNode;
        } else {
            newNode.setNext(firstNode);
            firstNode = newNode;
        }

        totalElements++;
    }

    public void insertAtEnd(T value) {
        Node<T> newNode = new Node<>(value);

        if (totalElements == 0) {
            firstNode = newNode;
            lastNode = newNode;
        } else {
            lastNode.setNext(newNode);
            lastNode = newNode;
        }

        totalElements++;
    }

    public Node<T> removeAtBeginning() {
        if (totalElements == 0) {
            return null;
        }

        Node<T> aux = firstNode;
        firstNode = firstNode.getNext();

        totalElements--;

        if (totalElements == 0) {
            lastNode = null;
        }

        return aux;
    }


    @Override
    public String toString() {
        if (this.totalElements == 0) {
            return "[ ]";
        }

        Node<T> currentNode = firstNode;
        StringBuilder builder = new StringBuilder("[");

        for (int i = 0; i < totalElements; i++) {
            builder.append(currentNode.getValue());

            if (i < totalElements - 1) {
                builder.append(", ");
            }

            currentNode = currentNode.getNext();
        }

        builder.append("]");
        return builder.toString();
    }

    // Design the other list methods.
//    Insert at the end, in order, remove at the end,
//    remove elements by value, search an element.
}