package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.InheritInverseConfiguration;
import tn.esprit.autoloc.web.dto.PaiementDTO;
import tn.esprit.autoloc.domain.Paiement;

@Mapper(componentModel = "spring")
public interface PaiementMapper {

    PaiementDTO toDTO(Paiement paiement);

    @InheritInverseConfiguration
    Paiement toEntity(PaiementDTO dto);
}