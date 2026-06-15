package fello.miage.repositories;

import fello.miage.modeles.BadgeEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BadgeRepository extends CrudRepository<BadgeEntity, Long> {

    boolean existsByNumero(Integer numero);

    Optional<BadgeEntity> findByNumero(Integer numero);
}
