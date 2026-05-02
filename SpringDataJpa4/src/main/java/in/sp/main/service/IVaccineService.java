package in.sp.main.service;

import java.util.List;

import in.sp.main.entity.Vaccine;

public interface IVaccineService {

    public Vaccine searchVaccineById(Integer id);

    public List<Vaccine> searchVaccineByGivenInfo(Vaccine vac);

    public String removeVaccineInfoByIds(Iterable<Integer> ids);
}