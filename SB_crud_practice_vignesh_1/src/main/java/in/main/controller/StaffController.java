package in.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.main.model.Staff;
import in.main.service.StaffServiceImplementation;

@RestController
public class StaffController {

	@Autowired
	private StaffServiceImplementation imp;
	
	@PostMapping("/create")
	public Staff createstaffinfo(@RequestBody Staff s) {
		return imp.createStaff(s);
			
	}
	
	@GetMapping("/show")
	public List<Staff> ShowStaffDeteils(){	
		return imp.showAllstaff();
	}
	
	@PutMapping("/update/{id}")
	public Staff updatestaffdetails(@RequestBody Staff s ,@PathVariable int id) {
		return imp.updateById(id, s);
	}
	@DeleteMapping("/delete/{id}")
	public String deletestaffdetails(@PathVariable int id) {
		
		imp.deleteById(id);
		return "Deleted Done";
	}
	
	
}




/*package in.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.main.model.Book;
import in.main.service.BookServiceImplementation;

@RestController
public class BookController {

	@Autowired
	private BookServiceImplementation imp;
//	1. autowire Service class to access Service functions
	
//	2. Url mapping for CRUD operation according to service functions
	
	
//	1. to create a new book details
	@PostMapping("/create")
	public Book createBookInfo(@RequestBody Book b) {
//		now going to access service class methods, by "imp" key created above
		return imp.createBook(b);
		
	}
	
//	2. to show all book info
	@GetMapping("/show")
	public List<Book> showBookDetails(){
		return imp.showAllbooks();
	}
	
//	3. Update book details by id
	@PutMapping("/update/{id}")
	public Book updateBookdetails(@RequestBody Book b ,@PathVariable int id) {
		
		return imp.updateById(id, b);
	}
	
//	4. Delete book details by id
	@DeleteMapping("/delete/{id}")
	public String deleteBookdetails(@PathVariable int id)
	{
//		to actually delete book info by id
		imp.deleteByid(id);
		return "Book info deleted successfully";
	}
	
	
	
}
*/