package model.dao;

import model.dao.impl.SellerDaoJDBC;
import model.entities.SellerDao;

public class DaoFactory {
	
	public static SellerDao createSellerDao() {
		return new SellerDaoJDBC();
	}

}
