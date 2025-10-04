package ParkingLot.Ticket;

public class TicketResponseDTO {
    private Double amount;
    private Integer slotId;
    private String message;

    public Integer getSlotId() {
        return slotId;
    }

    public void setSlotId(Integer slotId) {
        this.slotId = slotId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "TicketResponseDTO{" +
                "amount=" + amount +
                ", slotId=" + slotId +
                ", message='" + message + '\'' +
                '}';
    }
}
