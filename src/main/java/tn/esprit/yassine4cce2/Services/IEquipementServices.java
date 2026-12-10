package tn.esprit.yassine4cce2.Services;

import tn.esprit.yassine4cce2.Domain.Equipement;
import java.util.List;

public interface IEquipementServices {
    Equipement addEquipement(Equipement equipement);
    Equipement updateEquipement(Equipement equipement);
    Equipement getEquipement(Long id);
    void deleteEquipement(Long id);
    List<Equipement> getAllEquipements();
}