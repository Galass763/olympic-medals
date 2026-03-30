package sn.uam.olympic_medals.repository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import sn.uam.olympic_medals.entity.Pays;

@DataJpaTest                      // Teste uniquement la couche JPA
@ActiveProfiles("test")           // Utilise la config de test (H2)
class PaysRepositoryTest {

    @Autowired
    private PaysRepository paysRepository;  // Accès réel à la base H2

    private Pays pays;

    @BeforeEach
    void setUp() {
        // Prépare les données
        pays = new Pays();
        pays.setCode("FRA");
        pays.setNom("France");
    }

    @Test
    void save_ShouldPersistPays() {
        // Teste la sauvegarde
        Pays saved = paysRepository.save(pays);

        // Vérifie que l'ID est généré
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCode()).isEqualTo("FRA");
    }

    @Test
    void findByCode_WithExistingCode_ShouldReturnPays() {
        // Sauvegarde un pays
        paysRepository.save(pays);

        // Teste la recherche par code
        Optional<Pays> found = paysRepository.findByCode("FRA");

        // Vérifie le résultat
        assertThat(found).isPresent();
        assertThat(found.get().getNom()).isEqualTo("France");
    }

    @Test
    void findByCode_WithNonExistingCode_ShouldReturnEmpty() {
        // Teste avec un code qui n'existe pas
        Optional<Pays> found = paysRepository.findByCode("XXX");

        // Vérifie que le résultat est vide
        assertThat(found).isEmpty();
    }

    @Test
    void existsByCode_WithExistingCode_ShouldReturnTrue() {
        // Sauvegarde un pays
        paysRepository.save(pays);

        // Teste l'existence du code
        boolean exists = paysRepository.existsByCode("FRA");

        // Vérifie que true est retourné
        assertThat(exists).isTrue();
    }

    @Test
    void existsByCode_WithNonExistingCode_ShouldReturnFalse() {
        // Teste avec un code qui n'existe pas
        boolean exists = paysRepository.existsByCode("XXX");

        // Vérifie que false est retourné
        assertThat(exists).isFalse();
    }

    @Test
    void delete_ShouldRemovePays() {
        // Sauvegarde un pays
        Pays saved = paysRepository.save(pays);
        
        // Supprime le pays
        paysRepository.deleteById(saved.getId());
        
        // Vérifie qu'il n'existe plus
        Optional<Pays> found = paysRepository.findById(saved.getId());
        assertThat(found).isEmpty();
    }
}
