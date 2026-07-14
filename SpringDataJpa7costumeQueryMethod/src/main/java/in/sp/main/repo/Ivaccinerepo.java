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
	
	
	/*
	 @Query("FROM Vaccine WHERE vaccineCompany=:company")
	 
	public List<Vaccine> searchByVaccineCompany( String company);
	
	
	   if  want  use native sql then we use it  without sql query or database name we acces the 
	 sql databases  by class names ex-FROM Vaccine WHERE vaccineCompany=:company";
	 
	
	
	 */
	
	
	
	@Query("FROM Vaccine WHERE vaccineCompany=:company")
	public List<Vaccine> searchByVaccineCompany(@Param ("company") String companyName);
	
	/* @Param use  beacuse here method name(company) is diffrent fro query(company) so we use
	here  @Param ("company") if we did not separatev name then wea are not write @Param
	in above you see we did not use @param beacuse method and queryParameter are same name (company)
*/	
	
	@Query("FROM Vaccine WHERE vaccineCompany IN(:comp1, :comp2)")
	// in means multiple data acces means comp1 comp2 are diffrent comany names
	public List<Vaccine> searchByVaccineCompany( String comp1,  String comp2);
	
	
@Query("SELECT vacciename,vaccineCompany FROM Vaccine WHERE cost  BETWEEN :startrange AND :maxRange")
// wehich coulumn we want means here vacciename vaccineCompany so we use here SELECT
List<String> searchVaccinesByCost(Double startrange,Double maxRange);



@Transactional
@Modifying
/* before just we acces the data but here we delete orn upadte datav means it affect
the database so we use here the @Transactionalans and @Modifying
*/
@Query("UPDATE Vaccine SET cost=:newPrice WHERE vacciename=:vacciename")
public int updatePriceByVaccineName(Double newPrice,String vacciename );



@Transactional
@Modifying
@Query("DELETE FROM  Vaccine  WHERE vacciename=:vacciename")
public int deleteVaccinesByVaccineNames(String vacciename );


@Transactional
@Modifying
@Query(value="INSERT INTO vaccine (id, vacciename, vaccine_company, cost) Values (?1, ?2, ?3, ?4)", nativeQuery = true)

// we here ?1, ?2, ?3, ?4 we insert data base datas by using class 1=id,2=vaccineName,3=vaccineCoimpany,4=cost

public int insertVaccinesInfo(Integer id,String vacciename,String vaccineCompany,Double cost );


@Query(value= "SELECT NOW() FROM DUAL" ,nativeQuery = true )
// it gives the time of may be oracle  or mySql
public LocalDateTime getTheSystemDateAndTime();



}
