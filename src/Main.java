//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    MyLinkedList<String> list =  new MyLinkedList<>();
    list.addFirst("Hello");
    list.addFirst("Hello");
    list.addLast("World");
    list.addLast("World");
    System.out.println(list.asString());
    System.out.println(list.size());
    System.out.println(list.get(2));
    list.set(2,"SET");
    System.out.println(list.asString());
    MyLinkedList<String> list2 =  new MyLinkedList<>();
    list2.addFirst("Hello");
    list2.removeFirst();
    System.out.println(list2.asString());
    System.out.println("list2.size() = " + list2.size());
    MyLinkedList<String> list3 =  new MyLinkedList<>();
    list3.addLast("World");
    list3.addLast("World");
    list3.addLast("World");
    list3.addLast("World");
    System.out.println(list3.asString());
    list3.removeLast();
    System.out.println(list3.asString());
    for (int i = 0; i < list3.size(); i++) {
        System.out.println(list3.get(i));
    }


}
