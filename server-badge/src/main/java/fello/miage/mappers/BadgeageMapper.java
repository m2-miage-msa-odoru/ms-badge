package fello.miage.mappers;

import fello.miage.modeles.BadgeageEntity;
import fello.miage.responses.BadgeageDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BadgeageMapper {

    BadgeageDTO toDTO(BadgeageEntity badgeageEntity);
}
