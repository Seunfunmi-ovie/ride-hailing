package ng.funmiRide.data.models;
import lombok.Data;


@Data
public class Booking{

    private String bookingId;
    private Location pickupLocation;
    private Location dropOffLocation;
    private boolean status;
}



