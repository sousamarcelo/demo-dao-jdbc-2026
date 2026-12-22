package model.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import db.DbException;
import model.dao.DepartmentDao;
import model.entities.Department;

public class DepartmentDaoJDBC implements DepartmentDao {
	
	private Connection conn = null;
	
	public DepartmentDaoJDBC(Connection conn) {
		this.conn = conn;
	}

	@Override
	public void insert(Department obj) {
		PreparedStatement st = null;
		try {
			st = conn.prepareStatement(
					"INSERT INTO department (Name) VALUES (?)",
					Statement.RETURN_GENERATED_KEYS
					);
			
			st.setString(1, obj.getName());
			
			int rowsAffecteds = st.executeUpdate();
			
			if (rowsAffecteds > 0) {
				ResultSet rs = st.getGeneratedKeys();
				if (rs.next()) {
					obj.setId(rs.getInt(1));
				}				
				
				DB.closeResultSet(null);
			} else {
				throw new DbException("Unexpected error! No rows affected!");
			}
			
		} catch (SQLException e) {
			throw new DbException(e.getMessage());
		} finally {
			DB.closePreparedStatement(st);
		}
		
	}

	@Override
	public void update(Department ob) {
		PreparedStatement st = null;
		try {
			st = conn.prepareStatement(
					"UPDATE department SET Name = ? WHERE Id = ?"
					);
			
			st.setString(1, ob.getName());
			st.setInt(2, ob.getId());
			
			int rowsAffected = st.executeUpdate();
			
			if (rowsAffected == 0) {
				throw new DbException("Non-existent department!");
			}
			
		} catch (SQLException e) {
			throw new DbException(e.getMessage());
		} finally {
			DB.closePreparedStatement(st);
		}
				
		
	}

	@Override
	public void deleteById(Integer id) {
		PreparedStatement st = null;
		try {
			st = conn.prepareStatement(
					"DELETE FROM department WHERE Id = ?"
					);
			
			st.setInt(1, id);
			
			int rowAffected = st.executeUpdate();
			
			if (rowAffected == 0) {
				throw new DbException("Department does not exist!");
			}
			
		} catch (SQLException e) {
			throw new DbException(e.getMessage());
		} finally {
			DB.closePreparedStatement(st);
		}
		
	}

	@Override
	public Department findById(Integer id) {
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			st = conn.prepareStatement(
					"SELECT * FROM department\r\n"
					+ "WHERE `Id` = ?;"
					);
			
			st.setInt(1, id);
			rs = st.executeQuery();
			Department dep = null;
			if (rs.next()) {
				dep = instantiateDepartment(rs);
				return dep;
			}			
			
			return null;
				
			
		} catch (SQLException e) {
			throw new DbException(e.getMessage());
		} finally {
			DB.closePreparedStatement(st);
			DB.closeResultSet(rs);			
		}		
	}
	
	private Department instantiateDepartment(ResultSet rs) throws SQLException {
		Department dep = new Department();
		dep.setId(rs.getInt("Id"));
		dep.setName(rs.getString("Name"));
		return dep;
		
	}


	@Override
	public List<Department> findAll() {
		PreparedStatement st = null;
		ResultSet rs = null;
		try {
			st = conn.prepareStatement("SELECT * FROM department");
			rs = st.executeQuery();
			
			List<Department> listDeps = new ArrayList<>();
			while (rs.next()) {
				Department dep = new Department(rs.getInt("Id"), rs.getString("Name"));
				listDeps.add(dep);
			}
			
			return listDeps;
			
		} catch (SQLException e) {
			throw new DbException(e.getMessage());
		} finally {
			DB.closePreparedStatement(st);
			DB.closeResultSet(rs);
		}	
	}
}
