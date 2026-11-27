package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.web.dto.*;

@Mapper(componentModel = "spring")
public interface IMapper {

    AgenceDTO toDto(Agence agence);

    @InheritInverseConfiguration
    Agence toEntity(AgenceDTO dto); @Mapping(source = "agence.idAgence", target = "idAgence")
    VehiculeDTO toDto(Vehicule vehicule);

    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);

    ReservationDTO toDto(Reservation reservation);

    @InheritInverseConfiguration
    Reservation toEntity(ReservationDTO dto);

    PaiementDTO toDto(Paiement paiement);

    @InheritInverseConfiguration
    Paiement toEntity(PaiementDTO dto);

    MaintenanceDTO toDto(Maintenance maintenance);

    @InheritInverseConfiguration
    Maintenance toEntity(MaintenanceDTO dto);


    EquipementDTO toDto(Equipement equipement);

    @InheritInverseConfiguration
    Equipement toEntity(EquipementDTO dto);

    EmployeDTO toDto(Employe employe);

    @InheritInverseConfiguration
    Employe toEntity(EmployeDTO dto);
    @Mapping(source = "reservation.idReservation", target = "idReservation")
    ContratDTO toDto(Contrat contrat);


    @InheritInverseConfiguration
    Contrat toEntity(ContratDTO dto);


    ClientDTO toDto(Client client);

    @InheritInverseConfiguration
    Client toEntity(ClientDTO dto);
}