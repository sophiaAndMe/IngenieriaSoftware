package ingsoftware.logic.usercases.administrador;

import java.util.Date;

import ingsoftware.data.repositories.ReservaRepository;
import ingsoftware.logic.usercases.reservaEntity;

public class makeReservationUserCase {

    private final ReservaRepository reservaRepository;

    public makeReservationUserCase(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    // no debemos compartir entidades en capas 
    public String makeReservation(String userName, Date fechaReserva, int numeroComensales) {
        // Lógica para hacer una reserva para un usuario

        var reservaBuilder = reservaEntity.builder()
                .userName(userName)
                .fechaReserva(fechaReserva)
                .estadoReserva("PENDIENTE")
                .mesaReservada(5)
                .numeroComesales(numeroComensales);

        reservaBuilder.reservaId(ingsoftware.logic.validators.UUIDReservers.generateUUID());
        reservaEntity reserva = reservaBuilder.build();

        try {
            reservaRepository.save(reserva);
        } catch (Exception e) {
            throw new RuntimeException("Failed to persist reservation", e);
        }

        return reserva.getReservaId();

    }
}
