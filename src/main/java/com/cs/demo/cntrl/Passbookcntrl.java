package com.cs.demo.cntrl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import com.cs.demo.Entity.Rdpassbook;
import com.cs.demo.pdto.UserPassbookDTO;
import com.cs.demo.repo.Passbookrepo;
import com.cs.demo.service.PassbookService;

@RestController

public class Passbookcntrl {

	 @Autowired
	 
	 
	    private Passbookrepo prepo;
	 
	 
	 // spring ai
	 
	 @GetMapping("/todayCollection")
	 public Double todayCollection() {

	     return prepo.getTodayCollection();
	 }

	 @GetMapping("/pendingInstallments")
	 public List<Rdpassbook> pendingInstallments() {

	     return prepo.findByFlag(0);
	 }

	 @GetMapping("/highestBalance")
	 public Object highestBalance() {

	     return prepo.highestBalanceCustomer();
	 }
	 
	 
	 
	 

	    // 🔹 Get all users
	    @GetMapping("/prduser")
	    public List<Rdpassbook> pb() {
	        return prepo.findAll();
	    }

	    // 🔹 Save user
	    @PostMapping("/psave")
	    public Rdpassbook saveps(@RequestBody Rdpassbook p) {
	        return prepo.save(p);
	    }

	    // 🔹 Update user
	    @PutMapping("/pupdt")
	    public Rdpassbook updtps(@RequestBody Rdpassbook p) {
	        return prepo.save(p);
	    }

	    // 🔹 Delete by id
	    @DeleteMapping("/pdelete/{id}")
	    public String deleteById(@PathVariable int id) {
	        if (prepo.existsById(id)) {
	            prepo.deleteById(id);
	            return "Student deleted successfully";
	        } else {
	            return "Student not found";
	        }
	    }
	
	    
	    @GetMapping("/pttl")
	    
		 public Map<String, Object> getSummary() {
		     Long total = prepo.getTotalAmt();
		     Map<String, Object> result = new HashMap<>();
		     result.put("total", total);
		     return result;
		 }

	    
	    
	    @GetMapping("/passbookById/{rid}")
	    public List<Rdpassbook> getByRid(@PathVariable("rid") int rid) {

	        return prepo.getAllByRid(rid);
	    }



	    @GetMapping("/details")
	    public List<Object[]> getDetails() {
	        return prepo.getUserPassbookDetails();
	    }
	    
	    
	    @GetMapping("/detail")
	    public List<UserPassbookDTO> getDetail() {
	        return prepo.getUserPassbookDetail();
	    }

	    @Autowired
	    private PassbookService service;
	    @GetMapping("/sdetail")
	    public List<UserPassbookDTO> getDetaill() {
	        return service.getDetail();
	    }
	    
             
	    @GetMapping("/user/{rid}")
	     public List<UserPassbookDTO> getUserPassbookDetailById(@PathVariable("rid") int rid) {
	     return service.getUserPassbookDetailById(rid);
	      }
       
	 
}
