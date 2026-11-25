package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.InheritInverseConfiguration;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.domain.Reservation;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    ReservationDTO toDTO(Reservation reservation);

    @InheritInverseConfiguration
    Reservation toEntity(ReservationDTO dto);
}