public class queuesone {
    int front;
    int rear;
    int[] arr;

    void queueone(){
        front = rear = -1;
        arr = new int[10];
    }
    boolean enqueue(int x) {
        if (rear == arr.length - 1) {
            System.out.println("Queue is overflowed");
        } else {
            arr[++rear] = x;
        }
        if (front == -1) {
            front++;
        }


        return false;
    }

    public void display() {
        if(rear == -1){
            System.out.println("Queue is empty");
        }
        else{
            for(int i = front ; i <= rear ; i++){
                System.out.println(arr[i] + " ");
            }
        }
    }

    public int dequeue() {

        int y = 1;
        if (front == -1 || front > rear) {
            System.out.println("Underflow");
        } else {
            y = arr[front++];
        }
        if (front > rear) {
            front = rear = -1;
            return y;
        }
        return y;
    }
    int peak(){
        if(rear == -1){
            return -1;
        }else{
            return arr[front];
        }
    }
}






