public class Main {

    public static void main(String[] args) {

        try {

            MyLinkedList list =
                    new MyLinkedList(20);

            list.addLast(40);
            list.addLast(10);
            list.addLast(30);
            list.addLast(20);

            System.out.println(
                    "Початковий список:");

            list.printList();

            list.sort();

            System.out.println(
                    "Сортування за зростанням:");

            list.printList();

            list.addLast(50);
            list.addLast(15);

            System.out.println(
                    "Перед сортуванням:");

            list.printList();

            DescendingComparator comparator =
                    new DescendingComparator();

            list.sort(comparator);

            System.out.println(
                    "Сортування за спаданням:");

            list.printList();

            MyLinkedList list1 =
                    new MyLinkedList(10);

            MyLinkedList list2 =
                    new MyLinkedList(10);

            list1.addLast(1);
            list1.addLast(2);

            list2.addLast(1);
            list2.addLast(2);
            list2.addLast(3);
            list2.addLast(4);

            int result =
                    list1.compareTo(list2);

            System.out.println();

            if (result < 0) {

                System.out.println(
                        "list2 більший");

            } else if (result > 0) {

                System.out.println(
                        "list1 більший");

            } else {

                System.out.println(
                        "Списки рівні");
            }

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }
}