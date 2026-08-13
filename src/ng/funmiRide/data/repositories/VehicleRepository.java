package ng.funmiRide.data.repositories;

import ng.funmiRide.data.models.Vehicle;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface VehicleRepository extends MongoRepository<Vehicle, String> {
}
