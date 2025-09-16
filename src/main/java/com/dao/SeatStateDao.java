package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class SeatStateDao {

    public boolean checkAndLockSeats(Connection con, int showId, List<Integer> seatIds) throws SQLException {
        String seatsInClause = seatIds.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        // This query locks the rows and verifies their current state
        String lockQuery = "SELECT state FROM seatstate "
                         + "WHERE show_id = ? AND seat_id IN (" + seatsInClause + ") FOR UPDATE";

        try (PreparedStatement lockStmt = con.prepareStatement(lockQuery)) {
            lockStmt.setInt(1, showId);
            try (ResultSet rs = lockStmt.executeQuery()) {
                // We need to check if we've successfully selected all the seats requested
                int seatsFound = 0;
                while (rs.next()) {
                    seatsFound++;
                    String currentState = rs.getString("state");
                    if (!"yet to book".equals(currentState)) {
                        // One of the seats is already booked or pending, so fail
                        return false;
                    }
                }
                // Check if the number of found rows matches the number of requested seat IDs
                return seatsFound == seatIds.size();
            }
        }
    }

    /**
     * Updates the state of the selected seats. This method assumes locks have already been acquired.
     */
    public boolean updateSeatState(Connection con, int showId, List<Integer> seatIds, String newState) throws SQLException {
        String seatsInClause = seatIds.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        String updateQuery = "UPDATE seatstate SET state = ? WHERE show_id = ? AND seat_id IN (" + seatsInClause + ")";

        try (PreparedStatement updateStmt = con.prepareStatement(updateQuery)) {
            updateStmt.setString(1, newState);
            updateStmt.setInt(2, showId);
            int updatedRows = updateStmt.executeUpdate();
            return updatedRows == seatIds.size();
        }
    }
}