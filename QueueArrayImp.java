public class QueueArrayImp {
    public static class QueueArray {
        int f = -1; // front
        int r = -1; // rear
        int arr[] = new int[90];
        int size = 0; // keeps track of current size

        // Add element to queue
        public void add(int data) {
            if (r == arr.length - 1) {
                System.out.println("Queue is Full");
                return;
            }
            if (f == -1) { // first element
                f = 0;
            }
            r++;
            arr[r] = data;
            size++;
            System.out.println(data + " added");
        }

        // Remove element from queue
        public int remove() {
            if (f == -1 || f > r) {
                System.out.println("Queue is Empty");
                return -1;
            }
            int val = arr[f];
            f++;
            size--;
            return val;
        }

        // Peek front element
        public int peek() {
            if (f == -1 || f > r) {
                System.out.println("Queue is Empty");
                return -1;
            }
            return arr[f];
        }

        // Get current size
        public int getSize() {
            return size;
        }

        // Display queue
        public void display() {
            if (f == -1 || f > r) {
                System.out.println("Queue is Empty");
                return;
            }
            System.out.print("Queue elements: ");
            for (int i = f; i <= r; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        QueueArray q = new QueueArray();

        q.add(10);
        q.add(20);
        q.add(30);
        q.display();

        System.out.println("Peek: " + q.peek());
        System.out.println("Current size: " + q.getSize());

        System.out.println("Removed: " + q.remove());
        System.out.println("Current size: " + q.getSize());

        System.out.println("Removed: " + q.remove());
        q.display();
        System.out.println("Current size: " + q.getSize());
    }
}
