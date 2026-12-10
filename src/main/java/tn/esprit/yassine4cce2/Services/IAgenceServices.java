package tn.esprit.yassine4cce2.Services;

import tn.esprit.yassine4cce2.Domain.Agence;

import java.util.List;

public interface IAgenceServices {
    Agence addAgence(Agence agence);
    Agence getAgence(Long id);
    List<Agence> getAllAgences();
    Agence updateAgence(Agence agence);
    void deleteAgence(Long id);
}