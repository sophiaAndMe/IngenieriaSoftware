package ingsoftware.logic.usercases.administrador;
import java.util.Date;

import ingsoftware.logic.usercases.reservaEntity;


public class makeReservationUserCase {

    // no debemos compartir entidades en capas 
    public String makeReservation(String userName, Date fechaReserva, int numeroComensales) {
        // Lógica para hacer una reserva para un usuario

    
        var reserva = reservaEntity.builder()
                .userName(userName)
                .fechaReserva(fechaReserva)
                .estadoReserva("PENDIENTE")
                .mesaReservada(5)
                .numeroComesales(numeroComensales);
        
            reserva.reservaId(ingsoftware.logic.validators.UUIDReservers.generateUUID());
        return reserva.build().getReservaId();

    }
}
