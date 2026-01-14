package pharmacie.entity;

import java.util.List;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter @Setter @NoArgsConstructor @RequiredArgsConstructor @ToString
public class Dispensaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NonNull @NotBlank
    private String nom;

    @Embedded // Les champs de AdressePostale deviendront des colonnes dans la table DISPENSAIRE
    private AdressePostale adresse;

    @NonNull @NotBlank
    private String region;

    @OneToMany(mappedBy = "dispensaire")
    @ToString.Exclude
    private List<Commande> commandes;
}