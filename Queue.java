public class Queue {
    private QNode front, rear;

    public Queue(){
        this.front = this.rear = null;
    }

    public void enqueue(ReservationEntry resevation){
        QNode newNode = new QNode(resevation);
        if (rear == null) {
            front = rear = newNode;

        }else{
            rear.next = newNode;
            rear = newNode;
        }

        System.out.println("Added to waiting list: " + resevation.getCustomerName());
    }

    public ReservationEntry dequeue(){
        if (isEmpty()) {
            System.out.println("Waiting list is Empty");
            return null;
        }
        ReservationEntry removevedReservation = front.resevation;
        front = front.next;
        if(front == null){
            rear = null;
        }
        System.out.println("Removed from waiting list: " + removevedReservation.getCustomerName());
        return removevedReservation;
    }


    public void display(){
        if (isEmpty()) {
            System.out.println("Waiting list is Empty");
            return;
        }

        System.out.print("Waiting list :  ");
        QNode current = front;

        while (current != null) {
            System.out.print(current.resevation.getCustomerName() + " ");
            current = current.next;
        }
        System.out.println();
    }

    public boolean isEmpty(){
        return front == null;
    }


    public QNode getFront(){
        return front;
    }
}
