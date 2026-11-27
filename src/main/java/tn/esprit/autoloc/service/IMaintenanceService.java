package tn.esprit.autoloc.service;

import java.util.List;

import tn.esprit.autoloc.web.dto.MaintenanceDTO;

public interface IMaintenanceService {
    MaintenanceDTO create(MaintenanceDTO maintenance);
    MaintenanceDTO findById(Long id);
    List<MaintenanceDTO> findAll();
    MaintenanceDTO update(Long id, MaintenanceDTO maintenance);
    void deleteById(Long id);
    List<MaintenanceDTO> findByIdVehicule(Long id);
    MaintenanceDTO affecterMaintenanceAVehicule(Long idMaintenance, Long idVehicule);
}