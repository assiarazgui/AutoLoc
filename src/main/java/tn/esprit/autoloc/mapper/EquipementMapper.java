package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.InheritInverseConfiguration;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import tn.esprit.autoloc.domain.Equipement;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    EquipementDTO toDTO(Equipement equipement);

    @InheritInverseConfiguration
    Equipement toEntity(EquipementDTO dto);
}