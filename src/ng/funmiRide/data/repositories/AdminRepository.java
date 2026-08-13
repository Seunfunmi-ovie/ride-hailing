package ng.funmiRide.data.repositories;

import ng.funmiRide.data.models.Admin;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AdminRepository extends MongoRepository<Admin,String> {

}
