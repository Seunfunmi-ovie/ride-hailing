package ng.funmiRide.data.models;

import lombok.Data;
import java.time.LocalDateTime;


@Data
public class Trip {
    private String tripId;
    private LocalDateTime startTime;
    private  LocalDateTime endTime;
    private double distance;
}


