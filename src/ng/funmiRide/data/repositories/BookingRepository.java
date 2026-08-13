package ng.funmiRide.data.repositories;

import ng.funmiRide.data.models.Booking;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookingRepository extends MongoRepository<Booking, String> {
}
