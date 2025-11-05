package com.pm.lab6;

import java.sql.*;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class ReadHandlerClass implements EventHandler<ActionEvent>{

	private ApplicationForm application;

	public ApplicationForm GetApplicationForm() {
		return application;
	}

	@Override
	public void handle(ActionEvent arg0) {
		
		String query = "SELECT * FROM week9_LabWork_PierreMoreau";
		
		try (
			Connection conn = DbConnection.getConnection();
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(query);
		) {
			while (rs.next()) {
				application = new ApplicationForm();
				application.setFirstName(rs.getString("first_name"));
				application.setLastName(rs.getString("last_name"));
				application.setEmail(rs.getString("email"));
				application.setWebsite(rs.getString("website"));
				application.setPosition(rs.getString("position"));
				application.setSalary(rs.getString("salary"));
				application.setStartDate(rs.getString("start_date"));
				application.setPhone(rs.getString("phone"));
				application.setFax(rs.getString("fax"));
				application.setRelocate(rs.getString("relocate"));
				application.setPreviousCompany(rs.getString("previous_company"));
				application.setComments(rs.getString("comments"));
			}
			
			System.out.println("Application Read");
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
