public class QNode {
    
    public ReservationEntry resevation;
        public QNode next;

        public QNode(ReservationEntry resevation){
            this.resevation = resevation;
            this.next = null;
        }

}
