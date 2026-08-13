package ng.funmiRide.data.models;

import lombok.Data;

import java.util.List;
@Data
public class Rider {

    private String name;
    private String userName;
    private List<String> savedDestination;
    private String paymentMethod;

}
