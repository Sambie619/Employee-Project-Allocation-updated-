package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.test.DBUtil;

public class UserDAO {

	public boolean saveUser(String username, String password) {
		boolean status = false;

		try (Connection conn = DBUtil.getConnection()) {

			PreparedStatement ps = conn.prepareStatement(
				"INSERT INTO users(username, password) VALUES (?, ?)");

			ps.setString(1, username);
			ps.setString(2, password);

			int i = ps.executeUpdate();

			if (i > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}
	
	public boolean userExists(String username) {
		boolean exists = false;

		try (Connection conn = DBUtil.getConnection()) {
			PreparedStatement ps = conn.prepareStatement(
				"SELECT * FROM users WHERE username=?");

			ps.setString(1, username);

			var rs = ps.executeQuery();

			if (rs.next()) {
				exists = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return exists;
	}
}