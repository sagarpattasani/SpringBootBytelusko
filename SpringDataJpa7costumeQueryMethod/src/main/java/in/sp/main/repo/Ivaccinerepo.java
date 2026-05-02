package in.sp.main.repo;

import java.time.LocalDateTime;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import in.sp.main.entity.Vaccine;
public interface Ivaccinerepo extends JpaRepository <Vaccine, Integer> {
	@Query("FROM Vaccine WHERE vaccineCompany=:company")
	public List<Vaccine> searchByVaccineCompany(@Param ("company") String companyName);
	
	
	
	@Query("FROM Vaccine WHERE vaccineCompany IN(:comp1, :comp2)")
	public List<Vaccine> searchByVaccineCompany( String comp1,  String comp2);
	
	
@Query("SELECT vacciename,vaccineCompany FROM Vaccine WHERE cost  BETWEEN :startrange AND :maxRange")
List<String> searchVaccinesByCost(Double startrange,Double maxRange);

@Transactional
@Modifying
@Query("UPDATE Vaccine SET cost=:newPrice WHERE vacciename=:vacciename")
public int updatePriceByVaccineName(Double newPrice,String vacciename );

@Transactional
@Modifying
@Query("DELETE FROM  Vaccine  WHERE vacciename=:vacciename")
public int deleteVaccinesByVaccineNames(String vacciename );


@Transactional
@Modifying
@Query(value="INSERT INTO vaccine (id, vacciename, vaccine_company, cost) Values (?1, ?2, ?3, ?4)", nativeQuery = true)
public int insertVaccinesInfo(Integer id,String vacciename,String vaccineCompany,Double cost );
@Query(value= "SELECT NOW() FROM DUAL" ,nativeQuery = true )
public LocalDateTime getTheSystemDateAndTime();



}
