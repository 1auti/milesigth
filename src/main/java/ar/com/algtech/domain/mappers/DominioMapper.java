package ar.com.algtech.domain.mappers;

import org.mapstruct.Mapper;

import ar.com.algtech.domain.dto.DominioDTO;
import ar.com.algtech.domain.model.DominioEntity;


/**
 * The persistent class for the dominios database table.
 * 
 */
@Mapper
public interface DominioMapper{
    DominioEntity toEntity(DominioDTO dto);
    DominioDTO toDTO(DominioEntity entity);
}