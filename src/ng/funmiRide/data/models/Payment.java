package ng.funmiRide.data.models;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Payment {

        private String paymentId;
        private double amount;
        private String paymentMethod;
        private LocalDateTime time;
}


