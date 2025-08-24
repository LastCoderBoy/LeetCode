package InterviewQ;

public class ConvertBinaryInLinkedList {
    public int getDecimalValue(ListNode head) {
        StringBuilder number = new StringBuilder();
        ListNode current = head;
        while(current != null){
            number.append(current.val);
            current = current.next;
        }

        return Integer.parseInt(String.valueOf(number), 2);
    }

    public static void main(String[] args) {

    }
}
