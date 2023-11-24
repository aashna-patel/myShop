package com.myshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.myshop.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
	/*@Query("SELECT cg FROM User cg LEFT JOIN FETCH cg.groups g WHERE g.code = 'admin' AND cg.company = :company")
	 List<User> findAdmins(@Param("company") String company);
	 
	 @Query("SELECT cg FROM User cg LEFT JOIN FETCH cg.groups g WHERE (UPPER(cg.firstname) like CONCAT('%',UPPER(:firstname),'%') or UPPER(cg.lastname) like CONCAT('%',UPPER(:lastname),'%') ) AND g.code = 'manager' AND cg.company = :company AND cg.status = :status")
	 List<User> findManagers(@Param("company") String company, @Param("firstname") String firstname, @Param("lastname") String lastname, @Param("status") Status status, Pageable pageable);*/
}
