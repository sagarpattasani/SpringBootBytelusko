package com.sagar.BatchProcessingApp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sagar.BatchProcessingApp.model.Costumer;
@Repository
public interface ICostumerRepo extends JpaRepository<Costumer, Integer> {

}
