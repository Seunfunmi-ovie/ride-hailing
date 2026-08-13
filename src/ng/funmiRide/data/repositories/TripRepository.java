package ng.funmiRide.data.repositories;

import ng.funmiRide.data.models.Trip;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TripRepository extends MongoRepository<Trip, String> {
}
