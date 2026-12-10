package tn.esprit.yassine4cce2.Services.Implis;

import tn.esprit.yassine4cce2.Domain.Agence;
import tn.esprit.yassine4cce2.Repository.IAgenceRepository;
import tn.esprit.yassine4cce2.Services.IAgenceServices;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServices implements IAgenceServices {

    private final IAgenceRepository iAgenceRepository;

    @Override
    public Agence addAgence(Agence agence) {
        return iAgenceRepository.save(agence);
    }

    @Override
    public Agence getAgence(Long id) {
        return iAgenceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException());
    }

    @Override
    public List<Agence> getAllAgences() {
        return iAgenceRepository.findAll();
    }

    @Override
    public Agence updateAgence(Agence agence) {
        return iAgenceRepository.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {
        iAgenceRepository.deleteById(id);
    }
}
