package tn.esprit.yassine4cce2.Services.Implis;

import tn.esprit.yassine4cce2.Domain.Equipement;
import tn.esprit.yassine4cce2.Repository.IEquipementRepository;
import tn.esprit.yassine4cce2.Services.IEquipementServices;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServices implements IEquipementServices {

    private final IEquipementRepository iEquipementRepository;

    @Override
    public Equipement addEquipement(Equipement equipement) {
        return iEquipementRepository.save(equipement);
    }

    @Override
    public Equipement updateEquipement(Equipement equipement) {
        return iEquipementRepository.save(equipement);
    }

    @Override
    public Equipement getEquipement(Long id) {
        return iEquipementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException());
    }

    @Override
    public void deleteEquipement(Long id) {
        iEquipementRepository.deleteById(id);
    }

    @Override
    public List<Equipement> getAllEquipements() {
        return iEquipementRepository.findAll();
    }
}