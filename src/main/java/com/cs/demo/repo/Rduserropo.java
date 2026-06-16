package com.cs.demo.repo;

 import org.springframework.data.jpa.repository.JpaRepository;

 import com.cs.demo.Entity.Rduser;

import java.util.Optional;


public interface Rduserropo extends JpaRepository<Rduser , Integer> {

	Optional<Rduser> findByName(String name);
}
