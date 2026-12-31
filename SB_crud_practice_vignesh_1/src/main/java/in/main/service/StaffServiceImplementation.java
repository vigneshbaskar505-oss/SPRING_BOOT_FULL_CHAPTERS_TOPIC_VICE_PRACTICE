package in.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.main.model.Staff;
import in.main.repo.Staff_repo;
@Service
public class StaffServiceImplementation implements Staff_services_interface{

	@Autowired
	private Staff_repo repo;
	
	
	
	@Override
	public Staff createStaff(Staff s) {
		// TODO Auto-generated method stub
		return repo.save(s);
	}

	@Override
	public List<Staff> showAllstaff() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Staff getstaffById(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public Staff updateById(int id, Staff s) {
		// TODO Auto-generated method stub
		Staff av=repo.findById(id).orElse(null);
		
		
		av.setName(s.getName());
		av.setSalary(s.getSalary());
		
		
		
		return repo.save(av);
	}

	@Override
	public void deleteById(int id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

}











/*

package in.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.main.model.Book;
import in.main.repo.BookRepo;

//to denote it is a service layer use @Service
@Service
public class BookServiceImplementation implements BookServiceInterface{

	
//	autowire repository in this service class
	@Autowired
	private BookRepo  repo;
	
	
//	1. Create book details and save it
	@Override
	public Book createBook(Book b) {
		// TODO Auto-generated method stub
		return repo.save(b);
	}

//	2. Show all book details
	@Override
	public List<Book> showAllbooks() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

//	3. show specific book details by id
	@Override
	public Book getbookById(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

//	4. update specific book details by id and also save new data
	@Override
	public Book updateById(int id, Book b) {
		
//		to first find available book details by id
		Book av=repo.findById(id).orElse(null);
		
//		to save new details using getter and setter using available data
		
		av.setName(b.getName());
		av.setPrice(b.getPrice());
		av.setQuantity(b.getQuantity());
//		to finally store the updated details in the database using "save()"
 		return repo.save(av) ;
	}

//	5. delete book details by Id
	@Override
	public void deleteByid(int id) {
		// TODO Auto-generated method stub
		 repo.deleteById(id);
	}

}
*/