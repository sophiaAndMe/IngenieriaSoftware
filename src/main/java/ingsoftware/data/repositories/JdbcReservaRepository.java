package ingsoftware.data.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

import javax.sql.DataSource;

import ingsoftware.logic.usercases.reservaEntity;

public final class JdbcReservaRepository implements ReservaRepository {

    private final DataSource dataSource;

    public JdbcReservaRepository(DataSource dataSource) {
        this.dataSource = dataSource;
        try {
            ensureTable();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void ensureTable() throws Exception {
        String sql = "CREATE TABLE IF NOT EXISTS reservas (" +
                "reserva_id VARCHAR(255) PRIMARY KEY, " +
                "user_name VARCHAR(255), " +
                "fecha_reserva TIMESTAMP, " +
                "estado_reserva VARCHAR(100), " +
                "mesa_reservada INTEGER, " +
                "numero_comesales INTEGER" +
                ")";
        try (Connection c = dataSource.getConnection(); Statement s = c.createStatement()) {
            s.execute(sql);
        }
    }

    @Override
    public void save(reservaEntity reserva) throws Exception {
        String insert = "INSERT INTO reservas (reserva_id, user_name, fecha_reserva, estado_reserva, mesa_reservada, numero_comesales) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = dataSource.getConnection(); PreparedStatement ps = c.prepareStatement(insert)) {
            ps.setString(1, reserva.getReservaId());
            ps.setString(2, reserva.getUserName());
            // Convert java.util.Date to java.sql.Timestamp for Postgres TIMESTAMP
            if (reserva.getFechaReserva() != null) {
                ps.setTimestamp(3, new java.sql.Timestamp(reserva.getFechaReserva().getTime()));
            } else {
                ps.setTimestamp(3, null);
            }
            ps.setString(4, reserva.getEstadoReserva());
            ps.setInt(5, reserva.getMesaReservada());
            ps.setInt(6, reserva.getNumeroComesales());
            ps.executeUpdate();
        }
    }
}
