package model.entities;

import java.util.List;

public interface SellerDao {
	
	void insert(Seller obj);
	void update(Seller ob);
	void deleteById(int id);
	Seller findById(int id);
	List<Seller> findAll();
	List<Seller> findByDepartment(Department department);

}
