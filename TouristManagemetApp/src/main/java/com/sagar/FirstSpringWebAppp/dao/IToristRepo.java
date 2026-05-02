package com.sagar.FirstSpringWebAppp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sagar.FirstSpringWebAppp.model.Tourist;

public interface IToristRepo extends JpaRepository<Tourist, Integer> {

}
