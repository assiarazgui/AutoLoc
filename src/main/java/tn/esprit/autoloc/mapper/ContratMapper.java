package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.InheritInverseConfiguration;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.domain.Contrat;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    ContratDTO toDTO(Contrat contrat);

    @InheritInverseConfiguration
    Contrat toEntity(ContratDTO dto);
}