package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.InheritInverseConfiguration;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.domain.Maintenance;

@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    MaintenanceDTO toDTO(Maintenance maintenance);

    @InheritInverseConfiguration
    Maintenance toEntity(MaintenanceDTO dto);
}