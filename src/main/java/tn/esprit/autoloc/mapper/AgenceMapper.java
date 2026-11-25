package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.InheritInverseConfiguration;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.domain.Agence;

@Mapper(componentModel = "spring")
public interface AgenceMapper {

    AgenceDTO toDTO(Agence agence);

    @InheritInverseConfiguration
    Agence toEntity(AgenceDTO dto);
}