package in.sp.main.service;

import java.util.List;

import in.sp.main.entity.Vaccine;

public interface IVaccineService {
public Iterable<Vaccine> fetchDetailsBySorting(boolean status,String... properties);
public List<Vaccine> fettchDetailsByPagination(int pgno, int pgsize,boolean status,String... properties);
public void fetchBypagination(int pagesize);



}