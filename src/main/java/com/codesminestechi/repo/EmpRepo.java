package com.codesminestechi.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codesminestechi.entities.Myemployee;
@Repository
public interface EmpRepo extends JpaRepository<Myemployee,Integer> {

}
