package ng.funmiRide.data.repositories;

import ng.funmiRide.data.models.Rider;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RiderRepository extends MongoRepository<Rider,String> {
}
