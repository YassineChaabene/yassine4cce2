package tn.esprit.yassine4cce2.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idAgence ;

    String nom ;
    String ville ;
    String adresse ;
    String telephone ;

    @JsonManagedReference
    @JsonIgnore
    @OneToMany(mappedBy = "agence")
    Set<Vehicule> vehicules ;

    @OneToMany(mappedBy = "agence")
    Set<Employe> employe ;


}
