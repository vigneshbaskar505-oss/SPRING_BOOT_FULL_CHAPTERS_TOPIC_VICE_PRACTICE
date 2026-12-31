package in.main.service;

import java.util.List;

import in.main.model.Staff;

public interface Staff_services_interface {
	
	Staff createStaff(Staff s);
	
	List<Staff> showAllstaff();

	Staff getstaffById(int id);
	
	Staff updateById(int id,Staff b);
	
    void deleteById(int id); 
	
}









/*

package in.main.service;

import java.util.List;

import in.main.model.Book;

public interface BookServiceInterface {

	
//	Crud function name to perform CRUD Operations
	
//	1. Create Book details
	Book createBook(Book b);
	//Book -- model class name to store book details
	
//	2. Read  Book details -- Now read all book details
	
	List<Book> showAllbooks();
	
//	3. Show specific book details by id 
	
	Book getbookById(int id);
	//int id  -- denotes it is a integer value to get specific book id
	
//	4. Update specific book details by id  -- int id
	//to update new details -- Book b
	
	Book updateById(int id,Book b);
	
	
//	5. Delete specific book details by id
	
	void deleteByid(int id);
}
*/