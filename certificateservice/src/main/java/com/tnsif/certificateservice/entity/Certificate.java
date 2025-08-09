package com.tnsif.certificateservice.entity;


	

	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import java.time.LocalDate;

	@Entity
	public class Certificate {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String recipientName;
	    private String courseName;
	    private LocalDate issueDate;
	    private String certificateId; // unique code
	    private String filePath; // path to generated PDF

	    // getters and setters
	

}
