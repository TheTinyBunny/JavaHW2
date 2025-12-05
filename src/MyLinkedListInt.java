public interface MyLinkedListInt<E> {
    //Create:
    boolean addFirst(E e);
    boolean addLast(E e);
    //Read:
    String asString();
    E get(int index);
    int size();
    //Update:
    void set(int index, E e);
    //Remove
    boolean remove(E e);
    boolean removeFirst();
    boolean removeLast();

}
