package com.myshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myshop.model.Status;

@Repository
public interface StatusRepository extends JpaRepository<Status, Integer> {
}
