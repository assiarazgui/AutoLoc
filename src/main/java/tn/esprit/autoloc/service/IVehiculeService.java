package tn.esprit.autoloc.service;

import java.util.List;

import tn.esprit.autoloc.web.dto.VehiculeDTO;

public interface IVehiculeService {
    VehiculeDTO create(VehiculeDTO vehicule);
    VehiculeDTO findById(Long id);
    List<VehiculeDTO> findAll();
    VehiculeDTO update(Long id, VehiculeDTO vehicule);
    void deleteById(Long id);
    VehiculeDTO affecterVehiculeAgence(Long idVehicule, Long idAgence);
    VehiculeDTO findReservationVehiculeByIdContrat(Long id);
    VehiculeDTO findVehiculeByIdMaintenance(Long id);
    VehiculeDTO affecterEquipementAVehicule(Long idVehicule, Long idEquipement);

}