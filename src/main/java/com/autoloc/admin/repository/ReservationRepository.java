package com.autoloc.admin.repository;

import com.autoloc.admin.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByStatut(String statut);

    long countByIdUtilisateur(Long id);
}
