package in.sp.main.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import in.sp.main.model.Costumer;

public interface IcostumerRepo extends MongoRepository<Costumer, String>{

}
