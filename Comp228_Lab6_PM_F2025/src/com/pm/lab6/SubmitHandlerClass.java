package com.pm.lab6;

import java.sql.*;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class SubmitHandlerClass implements EventHandler<ActionEvent>{

	private ApplicationForm application;

	public SubmitHandlerClass(ApplicationForm application) {
		this.application = application;
	}

	@Override
	public void handle(ActionEvent arg0) {

		try (
			Connection conn = DbConnection.getConnection();
		) {

			String query = "INSERT INTO week9_LabWork_PierreMoreau "
				+ "(first_name, last_name, email, website, position, salary, start_date, phone, fax, relocate, previous_company, comments) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
				
			try (PreparedStatement ps = conn.prepareStatement(query)) {
				ps.setString(1, application.getFirstName());
				ps.setString(2, application.getLastName());
				ps.setString(3, application.getEmail());
				ps.setString(4, application.getWebsite());
				ps.setString(5, application.getPosition());
				ps.setString(6, application.getSalary());
				ps.setString(7, application.getStartDate());
				ps.setString(8, application.getPhone());
				ps.setString(9, application.getFax());
				ps.setString(10, application.getRelocate());
				ps.setString(11, application.getPreviousCompany());
				ps.setString(12, application.getComments());
				ps.executeUpdate();
			}
			
			System.out.println("Application Sent");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
