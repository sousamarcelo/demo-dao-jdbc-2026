package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.entities.Department;

public class Program2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		DepartmentDao departmentDao = DaoFactory.createDepartmentDao();
		
		System.out.println("=== TEST 1: department findById ===");
		System.out.print("Digite o codigo de um departamente: ");
		int id = sc.nextInt();
		Department dep = departmentDao.findById(id);
		if (dep == null) {
			System.out.println("Department does not exist");
		} else {
			System.out.println(dep);
		}
		
		System.out.println("\n=== TEST 2: department findAll ===");
		List<Department> list = departmentDao.findAll();
		for(Department x : list) {
			System.out.println(x);
		}

	}

}
