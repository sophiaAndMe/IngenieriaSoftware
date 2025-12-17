package ingsoftware.logic.usercases;

import java.util.Date;

import lombok.Builder;
import lombok.Data;



@Data
@Builder
public class reservaEntity {
 
    private String reservaId;
    private String userName;
    private Date fechaReserva;
    private String estadoReserva;
    private int mesaReservada;
    private int numeroComesales;
    
}
