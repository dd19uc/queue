package pkg;
// هذا الكلاس يمثل الطابور (Queue) الخاص بنا
class MyQueue {
    private int arr[];      // المصفوفة لتخزين عناصر الطابور
    private int capacity;   // أقصى حجم للطابور
    private int front;      // مؤشر المقدمة (مكان الحذف)
    private int rear;       // مؤشر المؤخرة (مكان الإضافة)
    private int size;       // العدد الحالي للعناصر

    // البنّاء (Constructor) لتهيئة الطابور
    public MyQueue(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0;         // نبدأ المقدمة من أول خانة
        rear = -1;         // المؤخرة تكون -1 (يعني لا يوجد عناصر بعد)
        size = 0;          // الحجم الحالي صفر
    }

    // دالة للتحقق إذا كان الطابور ممتلئ
    // نستخدم (if)
    public boolean isFull() {
        // إذا كان الحجم يساوي السعة القصوى، الطابور ممتلئ
        if (size == capacity) {
            return true;
        }
        return false;
    }

    // دالة للتحقق إذا كان الطابور فارغ
    // نستخدم (if)
    public boolean isEmpty() {
        // إذا كان الحجم صفر، الطابور فارغ
        if (size == 0) {
            return true;
        }
        return false;
    }

    // دالة لإضافة عنصر (Enqueue) إلى مؤخرة الطابور
    public void enqueue(int item) {
        // 1. التحقق إذا كان الطابور ممتلئ
        if (isFull()) {
            System.out.println("we cant add more"+ item);
            return; // نخرج من الدالة
        }

        // 2. إذا لم يكن ممتلئ، نجد مكان المؤخرة (rear) الجديد
        // نستخدم عملية المود (%) لجعل المؤشر "دائري"
        // إذا وصل rear لنهاية المصفوفة، سيعود للصفر
        rear = (rear + 1) % capacity;

        // 3. نضيف العنصر في مكان المؤخرة الجديد
        arr[rear] = item;

        // 4. نزيد الحجم
        size++;
        System.out.println("added successfuly " + item + " (front=" + front + ", rear=" + rear + ")");
    }

    // دالة لحذف عنصر (Dequeue) من مقدمة الطابور
    public int dequeue() {
        // 1. التحقق إذا كان الطابور فارغ
        if (isEmpty()) {
            System.out.println("eror the queue is empty");
            return -1; // نرجع قيمة خطأ (أو null إذا كان النوع غير بدائي)
        }

        // 2. إذا لم يكن فارغ، نحفظ العنصر الموجود في المقدمة (front)
        int item = arr[front];

        // 3. نحرك مؤشر المقدمة (front) خطوة للأمام
        // نستخدم المود (%) لجعله "دائري"
        front = (front + 1) % capacity;

        // 4. ننقص الحجم
        size--;
        System.out.println("successfuly deleted " + item + " (front=" + front + ", rear=" + rear + ")");
        return item;
    }

    // دالة لمعرفة العنصر في المقدمة (بدون حذفه)
    public int peekFront() {
        if (isEmpty()) {
            System.out.println("the queue is empty");
            return -1;
        }
        return arr[front];
    }

    // دالة لعرض جميع عناصر الطابور (هنا نستخدم for)
    public void display() {
        if (isEmpty()) {
            System.out.println("the queue is empty");
            return;
        }

        System.out.print("the queue elements [");
        
        // نحتاج تتبع للمؤشر (i) وعدد العناصر (count)
        int i = front;
        
        // نستخدم (for) للمرور على (size) من العناصر
        for (int count = 0; count < size; count++) {
            
            System.out.print(arr[i]); // نطبع العنصر الحالي
            
            // نتحرك للمكان التالي بشكل دائري
            i = (i + 1) % capacity;
            
            // نضيف فاصلة إذا لم يكن هذا آخر عنصر
            if (count < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}