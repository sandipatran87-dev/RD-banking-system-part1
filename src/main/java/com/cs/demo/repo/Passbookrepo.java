package com.cs.demo.repo;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cs.demo.Entity.Rdpassbook;
import com.cs.demo.pdto.UserPassbookDTO;

public interface Passbookrepo extends JpaRepository<Rdpassbook , Integer> {
	@Query(value = "SELECT SUM(rdamt) FROM rdpassbook", nativeQuery = true)
	Long getTotalAmt();
	
	
	  @Query(value = "SELECT * FROM rdpassbook WHERE rid = :rid", nativeQuery = true)
	    List<Rdpassbook> getAllByRid(@Param("rid") int rid);
	  
	  @Query(value = "SELECT rduser.name, rduser.acno, rdpassbook.rdamt, rdpassbook.rddate " +
	            "FROM rduser INNER JOIN rdpassbook ON rduser.rid = rdpassbook.rid",
	    nativeQuery = true)
	List<Object[]> getUserPassbookDetails();

	
	  @Query(value = "SELECT rduser.name, rduser.acno, rdpassbook.rdamt, rdpassbook.rddate " +
		        "FROM rduser INNER JOIN rdpassbook ON rduser.rid = rdpassbook.rid",
		         nativeQuery = true)
		          List<UserPassbookDTO> getUserPassbookDetail();
	  
	  @Query(value = "select rduser.name, rduser.acno, rdpassbook.rdamt, rdpassbook.rddate " +
              "from rduser inner join rdpassbook " +
              "on rduser.rid = rdpassbook.rid " +
              "where rdpassbook.rid = :rid",
              nativeQuery = true)
             List<UserPassbookDTO> getUserPassbookDetailById(@Param("rid") int rid);
	

}