package fello.miage.repositories;

import fello.miage.modeles.BadgeageEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BadgeageRepository extends CrudRepository<BadgeageEntity, Long> {
}
