package in.main.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Staff {

	
	
	  @Id
	  @GeneratedValue(strategy=GenerationType.IDENTITY)
	   private Integer id;
	   
	  @Column
	   private String name;
	   @Column
	   private Long salary;
	   
 	   public Integer getId() {
		   return id;
	   }

	   public void setId(Integer id) {
		   this.id = id;
	   }

	   public String getName() {
		   return name;
	   }

	   public void setName(String name) {
		   this.name = name;
	   }

	   public Long getSalary() {
		   return salary;
	   }

	   public void setSalary(Long salary) {
		   this.salary = salary;
	   }

	   public Staff(Integer id, String name, Long salary) {
	
		this.id = id;
		this.name = name;
		this.salary = salary;
	   }

	   public Staff() {
		
	   }
	   
	   
	   
	   
	   
}
