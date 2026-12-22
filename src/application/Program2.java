package application;

import java.util.List;
import java.util.Scanner;

import db.DB;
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
		
		System.out.println("\n=== TEST 3: department insert ===");
		Department newDep = new Department(null, "Aviation");
		departmentDao.insert(newDep);
		System.out.println("Inserted! new id = " + newDep.getId());
		
		System.out.println("\n=== TEST 4: department update ===");
		System.out.print("Enter the department number: ");
		int departmentId = sc.nextInt();
		dep = departmentDao.findById(departmentId);
		System.out.print("New name: ");
		sc.nextLine();
		String UpdateName = sc.nextLine();
		dep.setName(UpdateName);
		departmentDao.update(dep);
		System.out.println("Update completed");
		
		System.out.println("\n=== TEST 5: department delete ===");
		System.out.print("department number that will be deleted");
		int delNumber = sc.nextInt();
		departmentDao.deleteById(delNumber);
		System.out.println("Delete completed!");
		
		DB.closeConnection();
		sc.close();
	}

}
