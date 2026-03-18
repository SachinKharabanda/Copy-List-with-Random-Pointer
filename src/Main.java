class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

public class Main {

    public static void main(String[] args) {

    }

    static Node copyRandomList(Node head) {

        if (head == null) {
            return null;
        }

        Node walker = head.next;
        Node copyHead = new Node(head.val);
        Node copyWalker = copyHead;
        int pos = 0;

        //create a list with all the elements in pointing next to each other
        while (walker != null) {
            copyWalker.next = new Node(walker.val);
            copyWalker = copyWalker.next;
            walker = walker.next;
        }


        //for each node go to random, start from the beggining of the linked list, count to random, then on our copy set random of the equivelent node
        walker = head; //start back at the beggining of the original
        copyWalker = copyHead;

        //walk through the list
        while (walker != null) {

            //check if random points to null, set random in copy to null
            if (walker.random == null) {
                copyWalker.random = null;
                copyWalker = copyWalker.next;
                walker = walker.next;
            } else {
                //Otherwise from the beggining walk until you find random, make a note of where it is
                Node randomFinder = head;
                Node random = walker.random;
                Node copyRandom = copyHead;

                while (randomFinder != random) {
                    pos++;
                    randomFinder = randomFinder.next;
                }

                //once found go through the copy to that position and set copyRandom to it
                for (int i = 0; i < pos; i++) {
                    copyRandom = copyRandom.next;
                }

                pos = 0;
                copyWalker.random = copyRandom;
                copyWalker = copyWalker.next;
                walker = walker.next;

            }

        }

        return copyHead;

    }

}
