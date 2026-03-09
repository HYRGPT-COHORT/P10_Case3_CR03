package com.deloitte.fts.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.deloitte.fts.model.Booking;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

/**
 * JDBC implementation of {@link BookingDao}.
 * JOIN queries enrich the Booking object with flight and user details.
 */
@Repository
public class BookingDaoImpl implements BookingDao {

    @Autowired
    private NamedParameterJdbcTemplate jdbc;

    // ---- RowMapper -------------------------------------------------------
    private static final RowMapper<Booking> BOOKING_ROW_MAPPER = new RowMapper<Booking>() {
        @Override
        public Booking mapRow(ResultSet rs, int rowNum) throws SQLException {
            Booking b = new Booking();
            b.setBookingId(rs.getLong("booking_id"));

            Date bd = rs.getDate("booking_date");
            if (bd != null) b.setBookingDate(bd.toLocalDate());

            Date jd = rs.getDate("journey_date");
            if (jd != null) b.setJourneyDate(jd.toLocalDate());

            b.setSeats(rs.getInt("seats"));
            b.setTotalPrice(rs.getBigDecimal("total_price"));
            b.setStatus(rs.getString("status"));
            b.setFlightId(rs.getLong("flight_id"));
            b.setUserId(rs.getLong("user_id"));

            // Enriched columns from JOIN (present only in specific queries)
            try { b.setFlightNumber(rs.getString("flight_number")); } catch (SQLException ignored) {}
            try { b.setSource(rs.getString("source"));              } catch (SQLException ignored) {}
            try { b.setDestination(rs.getString("destination"));    } catch (SQLException ignored) {}
            try { b.setUserEmail(rs.getString("email"));            } catch (SQLException ignored) {}
            try {
                Timestamp dep = rs.getTimestamp("departure_time");
                if (dep != null) b.setDepartureTime(dep.toLocalDateTime());
            } catch (SQLException ignored) {}
            try {
                Timestamp arr = rs.getTimestamp("arrival_time");
                if (arr != null) b.setArrivalTime(arr.toLocalDateTime());
            } catch (SQLException ignored) {}

            return b;
        }
    };

    // ---- DAO methods -----------------------------------------------------
    @Override
    public long save(Booking booking) {
        String sql = "INSERT INTO booking " +
                     "(booking_date, journey_date, seats, total_price, status, flight_id, user_id) " +
                     "VALUES (:bookingDate, :journeyDate, :seats, :totalPrice, :status, :flightId, :userId)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("bookingDate",  Date.valueOf(booking.getBookingDate()))
                .addValue("journeyDate",  Date.valueOf(booking.getJourneyDate()))
                .addValue("seats",        booking.getSeats())
                .addValue("totalPrice",   booking.getTotalPrice())
                .addValue("status",       booking.getStatus())
                .addValue("flightId",     booking.getFlightId())
                .addValue("userId",       booking.getUserId());
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(sql, params, keyHolder);
        return keyHolder.getKey().longValue();
    }

    @Override
    public Optional<Booking> findById(long bookingId) {
        String sql = "SELECT b.*, f.flight_number, f.source, f.destination, f.departure_time, f.arrival_time, u.email " +
                     "FROM booking b " +
                     "JOIN flight f ON b.flight_id = f.flight_id " +
                     "JOIN users  u ON b.user_id   = u.user_id " +
                     "WHERE b.booking_id = :bookingId";
        MapSqlParameterSource params = new MapSqlParameterSource("bookingId", bookingId);
        List<Booking> list = jdbc.query(sql, params, BOOKING_ROW_MAPPER);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    @Override
    public List<Booking> findByUserId(long userId) {
        String sql = "SELECT b.*, f.flight_number, f.source, f.destination, f.departure_time, f.arrival_time " +
                     "FROM booking b " +
                     "JOIN flight f ON b.flight_id = f.flight_id " +
                     "WHERE b.user_id = :userId " +
                     "ORDER BY b.booking_date DESC";
        MapSqlParameterSource params = new MapSqlParameterSource("userId", userId);
        return jdbc.query(sql, params, BOOKING_ROW_MAPPER);
    }

    @Override
    public List<Booking> findAll() {
        String sql = "SELECT b.*, f.flight_number, f.source, f.destination, f.departure_time, f.arrival_time, u.email " +
                     "FROM booking b " +
                     "JOIN flight f ON b.flight_id = f.flight_id " +
                     "JOIN users  u ON b.user_id   = u.user_id " +
                     "ORDER BY b.booking_date DESC";
        return jdbc.query(sql, new MapSqlParameterSource(), BOOKING_ROW_MAPPER);
    }

    @Override
    public int countBookedSeats(long flightId) {
        String sql = "SELECT COALESCE(SUM(seats), 0) FROM booking " +
                     "WHERE flight_id = :flightId AND status = 'BOOKED'";
        MapSqlParameterSource params = new MapSqlParameterSource("flightId", flightId);
        Integer count = jdbc.queryForObject(sql, params, Integer.class);
        return count == null ? 0 : count;
    }

    @Override
    public void updateStatus(long bookingId, String status) {
        String sql = "UPDATE booking SET status = :status WHERE booking_id = :bookingId";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("status",    status)
                .addValue("bookingId", bookingId);
        jdbc.update(sql, params);
    }
}
