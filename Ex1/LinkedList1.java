
/**
 * LinkedList1 class.
 */
public class LinkedList1 {

    /**
     * The nested class Node.
     */
    private static class Node {
        String value;
        Node next;
    }

    // Instance variable
    /**
     * A pointer to the first node in the linked list.
     * If the list is empty, the value is null.
     */
    private Node head;

    /**
     * Searches the list for a specified item.
     * 
     * @param searchItem the item that is to be searched for
     * @return true if searchItem is one of the items in the list or false if not
     */
    public boolean find(String obj) {

        // YOUR CODE COMES HERE
        Node current = head;

        while (current != null) {
            if (current.value.equals(obj)) {
                return true;
            }
            current = current.next;
        }
        return false;

    } // end of find()

    /**
     * Remove a specified item from the list, if that item is present.
     */
    public boolean remove(String obj) {

        if (head == null) {
            // The list is empty.
            // YOUR FIRST PIECE OF CODE COMES HERE
            return false;
        }

        // YOUR SECOND PIECE OF CODE COME HERE
        Node current = head.next;
        Node prevNode = head;

        if (head.value.equals(obj)) {
            head = head.next;
            return true;
        }

        while (current != null) {
            if (current.value.equals(obj)) {
                // remove the item
                prevNode.next = current.next;
                return true;
            }
            current = current.next;
            prevNode = prevNode.next;
        }
        return false;

    } // end of remove()

    /**
     * Add a specified item to the list, keeping the list in order.
     * 
     */
    public void add(String obj) {

        Node newNode; // A Node to contain the new item.
        newNode = new Node();
        newNode.value = obj; // newNode.next is null.

        if (head == null) {
            // The new item is the first (and only) one in the list.
            // YOUR FIRST PIECE OF CODE COMES HERE
            head = newNode;
            return;
        }

        // YOUR SECOND PIECE OF CODE COME HERE
        Node currNode = head.next;
        Node prevNode = head;

        if (prevNode.value.compareTo(obj) > 0) {
            head = newNode;
            head.next = prevNode;
            return;
        }

        while(currNode != null) {
            // currNode unicode value is bigger than obj
            if(currNode.value.compareTo(obj) > 0) {
                prevNode.next = newNode;
                newNode.next = currNode;
                return;
            }
            currNode = currNode.next;
            prevNode = prevNode.next;
        }

        prevNode.next = newNode;
        return;

    } // end of add()

    /**
     * Returns an array that contains all the elements in the list.
     * If the list is empty, the return value is an array of length zero.
     */
    public String[] getList() {
        String[] elements; // An array to hold the list elements.

        /*
         * First, go through the list and count the number
         * of elements that it contains.
         */

        // YOUR FIRST PIECE OF CODE COMES HERE

        int count = 0;
        Node currNode = head;
        
        while (currNode != null) {
            ++count;
            currNode = currNode.next;
        }

        /*
         * Create an array just large enough to hold all the
         * list elements. Go through the list again and
         * fill the array with elements from the list.
         */

        // YOUR SECOND PIECE OF CODE COMES HERE

        elements = new String[count];
        currNode = head;

        for (int i = 0; i < elements.length; i++) {
            elements[i] = currNode.value;
            currNode = currNode.next;
        }

        return elements;

    } // end of getList()

} // end of LinkedList1 class
