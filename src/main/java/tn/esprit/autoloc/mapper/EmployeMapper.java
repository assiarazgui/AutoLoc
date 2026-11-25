package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.InheritInverseConfiguration;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import tn.esprit.autoloc.domain.Employe;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    EmployeDTO toDTO(Employe employe);

    @InheritInverseConfiguration
    Employe toEntity(EmployeDTO dto);
}
