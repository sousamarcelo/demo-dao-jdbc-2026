package model.entities;

import java.util.List;

public interface SellerDao {
	
	void insert(Seller obj);
	void update(Seller ob);
	void deleteById(Seller id);
	Seller findById(Seller id);
	List<Seller> findAll();

}
