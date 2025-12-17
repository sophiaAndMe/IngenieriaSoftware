package ingsoftware.controllers.services;

import java.util.Date;


import ingsoftware.logic.usercases.administrador.makeReservationUserCase;


public class makeReservationService {
    
    private makeReservationUserCase userCase;


    // injectamos y esta atado al caso de uso
    public makeReservationService(makeReservationUserCase userCase) {
        this.userCase = userCase;
    }

    public String makeReservation(String userName, Date fechaReserva, int numeroComensales)
     {
    
        return userCase.makeReservation( userName, fechaReserva, numeroComensales);
    }


}
