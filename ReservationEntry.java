import java.time.LocalDateTime;

public class ReservationEntry {
    private String customerName;
    private LocalDateTime recervationTime;
    private int seatNumber;

    public ReservationEntry(String customerName, LocalDateTime recervationTime, int seatNumber){
        this.customerName = customerName;
        this.recervationTime = recervationTime;
        this.seatNumber = seatNumber;
    }
    
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDateTime getRecervationTime() {
        return recervationTime;
    }

    public void setRecervationTime(LocalDateTime recervationTime) {
        this.recervationTime = recervationTime;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    @Override
    public String toString(){
        return "ReservationEntry{" +
            "customerName='" + customerName + '\'' +
            ", recervationTime=" + recervationTime +
            ", seatNumber=" + seatNumber +
            '}';
    }
}
