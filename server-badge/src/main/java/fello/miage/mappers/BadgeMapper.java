package fello.miage.mappers;

import fello.miage.modeles.BadgeEntity;
import fello.miage.responses.BadgeDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BadgeMapper {

    BadgeDTO toDTO(BadgeEntity badgeEntity);
}
