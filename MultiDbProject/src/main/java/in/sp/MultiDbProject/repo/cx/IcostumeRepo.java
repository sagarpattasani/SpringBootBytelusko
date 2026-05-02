package in.sp.MultiDbProject.repo.cx;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.MultiDbProject.model.costumer.Costumer;

public interface IcostumeRepo  extends JpaRepository<Costumer, Integer> {

}
