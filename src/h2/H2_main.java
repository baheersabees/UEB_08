package h2;

public class H2_main {
    public static void main(String[] args) {
        SimpleList myList = new SimpleList();
        
        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);
        
        System.out.println("Initial list: " + printList(myList));
        
        boolean insertSuccess = myList.insertAfter(45, 4);
        System.out.println("Insert 4 after 45: " + (insertSuccess ? "Success" : "Failed"));
        System.out.println("After insertAfter(45, 4): " + printList(myList));
        
        Node foundNode = myList.findFirst(45);
        System.out.println("findFirst(45) value: " + (foundNode != null ? foundNode.value : "Not found"));
        
        boolean deleteSuccess = myList.delete(45);
        System.out.println("Delete 45: " + (deleteSuccess ? "Success" : "Failed"));
        System.out.println("After delete(45): " + printList(myList));
        
        Node first = myList.getFirst();
        Node last = myList.getLast();
        System.out.println("First value: " + (first != null ? first.value : "null"));
        System.out.println("Last value: " + (last != null ? last.value : "null"));
    }
    
    public static String printList(SimpleList list) {
        StringBuilder sb = new StringBuilder();
        Node current = list.getFirst();
        while (current != null) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(current.value);
            current = current.next;
        }
        return sb.toString();
    }
}
