package com.sagar.FirstSpringWebAppp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sagar.FirstSpringWebAppp.entity.Passanger;

public interface ITicketRepo extends JpaRepository<Passanger, Integer> {

}
