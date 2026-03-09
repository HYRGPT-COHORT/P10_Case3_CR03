package com.deloitte.fts.dao;

import com.deloitte.fts.config.AppConstants;
import com.deloitte.fts.model.Ticket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * JDBC implementation of {@link TicketDao}.
 */
@Repository
public class TicketDaoImpl implements TicketDao {

    @Autowired
    private NamedParameterJdbcTemplate jdbc;

    // ---- RowMapper -------------------------------------------------------
    private static final RowMapper<Ticket> TICKET_ROW_MAPPER = new RowMapper<Ticket>() {
        @Override
        public Ticket mapRow(ResultSet rs, int rowNum) throws SQLException {
            Ticket t = new Ticket();
            t.setPnrNo(rs.getLong("pnr_no"));
            t.setPassengerName(rs.getString("passenger_name"));
            t.setGender(rs.getString("gender"));
            t.setAge(rs.getInt("age"));

            Date jd = rs.getDate("journey_date");
            if (jd != null) t.setJourneyDate(jd.toLocalDate());

            t.setSeatNo(rs.getString("seat_no"));
            t.setStatus(rs.getString("status"));
            t.setBookingId(rs.getLong("booking_id"));
            return t;
        }
    };

    // ---- DAO methods -----------------------------------------------------
    @Override
    public long save(Ticket ticket) {
        String sql = "INSERT INTO ticket " +
                     "(passenger_name, gender, age, journey_date, seat_no, status, booking_id) " +
                     "VALUES (:passengerName, :gender, :age, :journeyDate, :seatNo, :status, :bookingId)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("passengerName", ticket.getPassengerName())
                .addValue("gender",        ticket.getGender())
                .addValue("age",           ticket.getAge())
                .addValue("journeyDate",   ticket.getJourneyDate() != null
                                           ? Date.valueOf(ticket.getJourneyDate()) : null)
                .addValue("seatNo",        ticket.getSeatNo())
                .addValue("status",        ticket.getStatus())
                .addValue("bookingId",     ticket.getBookingId());
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(sql, params, keyHolder);
        return keyHolder.getKey().longValue();
    }

    @Override
    public List<Ticket> findByBookingId(long bookingId) {
        String sql = "SELECT * FROM ticket WHERE booking_id = :bookingId ORDER BY pnr_no";
        MapSqlParameterSource params = new MapSqlParameterSource("bookingId", bookingId);
        return jdbc.query(sql, params, TICKET_ROW_MAPPER);
    }

    @Override
    public List<Ticket> findByUserId(long userId) {
        String sql = "SELECT t.* FROM ticket t " +
                     "JOIN booking b ON t.booking_id = b.booking_id " +
                     "WHERE b.user_id = :userId " +
                     "ORDER BY t.pnr_no";
        MapSqlParameterSource params = new MapSqlParameterSource("userId", userId);
        return jdbc.query(sql, params, TICKET_ROW_MAPPER);
    }

    @Override
    public void cancelByBookingId(long bookingId) {
        String sql = "UPDATE ticket SET status = :status WHERE booking_id = :bookingId";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("status",    AppConstants.STATUS_CANCELLED)
                .addValue("bookingId", bookingId);
        jdbc.update(sql, params);
    }
}
