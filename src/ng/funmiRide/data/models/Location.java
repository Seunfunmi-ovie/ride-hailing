package ng.funmiRide.data.models;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Location {

    private double latitude;
    private double longitude;
    private LocalDateTime time;

}
