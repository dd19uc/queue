package pkg;
public class QueueExample {
    public static void main(String[] args) {
        
        // 1. ننشئ طابور بحجم 5
        MyQueue queue = new MyQueue(5);

        // 2. نضيف عناصر (Enqueue)
        queue.enqueue(10); // front=0, rear=0
        queue.enqueue(20); // front=0, rear=1
        queue.enqueue(30); // front=0, rear=2
        queue.enqueue(40); // front=0, rear=3

        // 3. نعرض الطابور
        queue.display(); // [10, 20, 30, 40]

        // 4. نحذف عناصر (Dequeue) - الحذف يتم من الـ front
        queue.dequeue();   // حذف 10 (front يتحرك إلى 1, rear يبقى 3)
        queue.dequeue();   // حذف 20 (front يتحرك إلى 2, rear يبقى 3)

        // 5. نعرض الطابور بعد الحذف
        queue.display(); // [30, 40]
        System.out.println("the element in the front now " + queue.peekFront()); // 30

        // 6. نضيف عناصر جديدة (لنرى كيف يتحرك rear)
        queue.enqueue(50); // front=2, rear=4
        queue.enqueue(60); // front=2, rear=0 (هنا حدث الدوران!)
        queue.enqueue(70); // front=2, rear=1

        // 7. نعرض الطابور بعد الدوران
        queue.display(); // [30, 40, 50, 60, 70]

        // 8. نحاول الإضافة والطابور ممتلئ
        queue.enqueue(80); // يطبع رسالة خطأ
        
        // 9. نحذف كل العناصر لنرى كيف يتحرك front
        queue.dequeue(); // حذف 30 (front=3)
        queue.dequeue(); // حذف 40 (front=4)
        queue.dequeue(); // حذف 50 (front=0)
        queue.dequeue(); // حذف 60 (front=1)
        queue.dequeue(); // حذف 70 (front=2)
        
        // 10. نعرض الطابور وهو فارغ
        queue.display(); // يطبع رسالة أنه فارغ

        // 11. نحاول الحذف وهو فارغ
        queue.dequeue(); // يطبع رسالة خطأ
    }
}
