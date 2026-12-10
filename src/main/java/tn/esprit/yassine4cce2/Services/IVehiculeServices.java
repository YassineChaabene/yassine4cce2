package tn.esprit.yassine4cce2.Services;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.yassine4cce2.Domain.Vehicule;

import java.util.List;
import org.yaml.snakeyaml.events.Event;

import java.util.List;

public interface IVehiculeServices {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Vehicule vehicule);
    Vehicule getVehicule(Long id);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule assignToAgence(Long idVehicule,Long idAgence);
    Vehicule assignToEquipements(Long idVehicule,Long idEquipement);
    Vehicule unassignFromAgence(Long idVehicule);

    Vehicule unassignEquipement(Long idVehicule, Long idEquipement);


}

