package ingsoftware.data.repositories;

import ingsoftware.logic.usercases.reservaEntity;

public interface ReservaRepository {
    void save(reservaEntity reserva) throws Exception;
}
