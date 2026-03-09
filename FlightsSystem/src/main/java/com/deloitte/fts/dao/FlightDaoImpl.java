package com.deloitte.fts.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.deloitte.fts.model.Flight;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * JDBC implementation of {@link FlightDao}.
 */
@Repository
public class FlightDaoImpl implements FlightDao {

    @Autowired
    private NamedParameterJdbcTemplate jdbc;

    // ---- RowMapper -------------------------------------------------------
    private static final RowMapper<Flight> FLIGHT_ROW_MAPPER = new RowMapper<Flight>() {
        @Override
        public Flight mapRow(ResultSet rs, int rowNum) throws SQLException {
            Flight f = new Flight();
            f.setFlightId(rs.getLong("flight_id"));
            f.setFlightNumber(rs.getString("flight_number"));
            f.setSource(rs.getString("source"));
            f.setDestination(rs.getString("destination"));

            // Use getObject for Java 8 time support (MySQL Connector 8+)
            Timestamp dep = rs.getTimestamp("departure_time");
            if (dep != null) f.setDepartureTime(dep.toLocalDateTime());

            Timestamp arr = rs.getTimestamp("arrival_time");
            if (arr != null) f.setArrivalTime(arr.toLocalDateTime());

            f.setCapacity(rs.getInt("capacity"));
            f.setPricePerSeat(rs.getBigDecimal("price_per_seat"));
            return f;
        }
    };

    // ---- DAO methods -----------------------------------------------------
    @Override
    public List<Flight> searchFlights(String source, String destination) {
        String sql = "SELECT * FROM flight " +
                     "WHERE LOWER(source) = LOWER(:source) " +
                     "  AND LOWER(destination) = LOWER(:destination) " +
                     "ORDER BY departure_time";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("source",      source)
                .addValue("destination", destination);
        return jdbc.query(sql, params, FLIGHT_ROW_MAPPER);
    }

    @Override
    public List<Flight> findAll() {
        String sql = "SELECT * FROM flight ORDER BY departure_time";
        return jdbc.query(sql, new MapSqlParameterSource(), FLIGHT_ROW_MAPPER);
    }

    @Override
    public Optional<Flight> findById(long flightId) {
        String sql = "SELECT * FROM flight WHERE flight_id = :flightId";
        MapSqlParameterSource params = new MapSqlParameterSource("flightId", flightId);
        List<Flight> list = jdbc.query(sql, params, FLIGHT_ROW_MAPPER);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    @Override
    public long save(Flight flight) {
        String sql = "INSERT INTO flight " +
                     "(flight_number, source, destination, departure_time, arrival_time, capacity, price_per_seat) " +
                     "VALUES (:flightNumber, :source, :destination, :departureTime, :arrivalTime, :capacity, :pricePerSeat)";
        MapSqlParameterSource params = buildParams(flight);
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(sql, params, keyHolder);
        return keyHolder.getKey().longValue();
    }

    @Override
    public void update(Flight flight) {
        String sql = "UPDATE flight SET " +
                     "  flight_number  = :flightNumber, " +
                     "  source         = :source, " +
                     "  destination    = :destination, " +
                     "  departure_time = :departureTime, " +
                     "  arrival_time   = :arrivalTime, " +
                     "  capacity       = :capacity, " +
                     "  price_per_seat = :pricePerSeat " +
                     "WHERE flight_id  = :flightId";
        MapSqlParameterSource params = buildParams(flight);
        params.addValue("flightId", flight.getFlightId());
        jdbc.update(sql, params);
    }

    @Override
    public void deleteById(long flightId) {
        String sql = "DELETE FROM flight WHERE flight_id = :flightId";
        jdbc.update(sql, new MapSqlParameterSource("flightId", flightId));
    }

    // ---- Helper ----------------------------------------------------------
    private MapSqlParameterSource buildParams(Flight f) {
        LocalDateTime dep = f.getDepartureTime();
        LocalDateTime arr = f.getArrivalTime();
        return new MapSqlParameterSource()
                .addValue("flightNumber",  f.getFlightNumber())
                .addValue("source",        f.getSource())
                .addValue("destination",   f.getDestination())
                .addValue("departureTime", dep != null ? Timestamp.valueOf(dep) : null)
                .addValue("arrivalTime",   arr != null ? Timestamp.valueOf(arr) : null)
                .addValue("capacity",      f.getCapacity())
                .addValue("pricePerSeat",  f.getPricePerSeat());
    }
}
