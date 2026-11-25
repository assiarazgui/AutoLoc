package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.InheritInverseConfiguration;
import tn.esprit.autoloc.web.dto.ClientDTO;
import tn.esprit.autoloc.domain.Client;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientDTO toDTO(Client client);

    @InheritInverseConfiguration
    Client toEntity(ClientDTO dto);
}
