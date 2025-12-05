

public class MyLinkedList<E> implements MyLinkedListInt<E> {


    private MyNode<E> head;
    private MyNode<E> tail;
    private int size;
    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }


    //CREATE
    @Override
    public boolean addFirst(E e) {
        MyNode<E> firstNode = new MyNode<>(e);
        if (head == null) {
            head = firstNode;
            tail = firstNode;
        } else {
            firstNode.next = head;
            head.prev = firstNode;
            head = firstNode;
        }
        size++;
        return true;
    }


    @Override
    public boolean addLast(E e) {
        MyNode<E> lastNode = new MyNode<>(e);
        if (head == null) {
            head = lastNode;
            tail = lastNode;
        } else {
            tail.next = lastNode;
            lastNode.prev =  tail;
            tail = lastNode;
        }
        size++;
        return true;
    }


    // READ
    @Override
    public String asString() {
        StringBuilder sb = new StringBuilder();
        MyNode<E> current = head;
        while (current != null) {
            sb.append(current.value + " ");
            current = current.next;
        }
        return sb.toString();
    }


    @Override
    public E get(int index) {
        MyNode<E> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.value;
    }


    @Override
    public int size() {
        return size;
    }


    //UPDATE
    @Override
    public void set(int index, E e) {
        MyNode<E> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        current.value = e;
    }


    //DELETE
    @Override
    public boolean remove(E e) {
        if (head == null) {
            return false;
        }
        if (head.value == e) {
            removeFirst();
        }
        MyNode<E> current = head;
        while (current.next != null && !current.next.value.equals(e)) {
            current = current.next;
        }
        if (current.next == null) {
            return false;
        }

        MyNode<E> remove = current.next;
        current.next = remove.next;
        if (remove.next != null) {
            remove.next.prev = current;
        }
        if (remove == tail) {
            tail = current;
        }
        size--;
        return true;
    }

    @Override
    public boolean removeFirst() {

        if (head == null) {
            return false;
        }
        if (head == tail){
            head = null;
            tail = null;
        }
        else {
            head = head.next;
            head.prev = null;
        }

        size--;
        return true;
    }

    @Override
    public boolean removeLast() {
        if (tail == null) {
            return false;
        }
        if (head == tail) {
            head = null;
            tail = null;
        }
        else {
            tail = tail.prev;
            tail.next = null;
        }

        size--;
        return true;
    }

    // ITERATOR



}
