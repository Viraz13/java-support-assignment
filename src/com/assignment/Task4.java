package com.assignment;

import java.sql.SQLException;
import java.util.List;

public class Task4 {

	
	 private DataSource dataSource;

	    public List<ReportEntry> fetchMonthlyReport(
	            String accountId,
	            int month,
	            int year) throws SQLException {

	        // FIX: Use try-with-resources to automatically close Connection
	        try (Connection conn = dataSource.getConnection();

	             // FIX: PreparedStatement will be closed automatically
	             PreparedStatement ps = conn.prepareStatement(
	                     "SELECT * FROM report_entries " +
	                     "WHERE account_id = ? AND MONTH(entry_date) = ? " +
	                     "AND YEAR(entry_date) = ?")) {

	            ps.setString(1, accountId);
	            ps.setInt(2, month);
	            ps.setInt(3, year);

	            // FIX: ResultSet will be closed automatically
	            try (ResultSet rs = ps.executeQuery()) {

	                List<ReportEntry> entries = new ArrayList<>();

	                while (rs.next()) {
	                    entries.add(mapRow(rs));
	                }

	                return entries;
	            }
	        }
	    }

	    
	
}
