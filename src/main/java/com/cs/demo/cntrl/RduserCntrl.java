package com.cs.demo.cntrl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cs.demo.Entity.Rduser;
import com.cs.demo.repo.Rduserropo;

import jakarta.validation.Valid;

@RestController
public class RduserCntrl {
	@Autowired
	private Rduserropo repo;
	
	
	// spring ai part
	
	 @GetMapping("/user/name/{name}")
	    public Rduser getUserByName(
	            @PathVariable("name") String name) {

	        return repo.findByName(name)
	                .orElseThrow(() ->
	                        new RuntimeException("User Not Found"));
	    }
	 
	 
	 
	 @GetMapping("/nominee/{name}")
	 public List<Rduser> getByNominee(
	         @PathVariable String name) {

	     return repo.findByNname(name);
	 }
	 
	 
	 
	 
	
	 
	 
	
	 // 🔹 Get all students
    @GetMapping("/rduser")
    public List<Rduser> pb() {
    	List <Rduser> lst=repo.findAll();
        return lst;
    }
    

    // 🔹 Save student
    @PostMapping("/save")
    public Rduser saveps(@Valid @RequestBody Rduser p) {
        return repo.save(p);
    }
    
    
    @PutMapping("/updt") 
	public Rduser updtps(@RequestBody Rduser p) {
		return repo.save(p);}
    
    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable("id") int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Student deleted successfully";
        } else {
            return "Student not found";
        }}

}
