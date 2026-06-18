package com.example.mscourier.mapper;

import com.example.mscourier.dao.entity.CourierEntity;
import com.example.mscourier.dto.CourierRequestDto;
import com.example.mscourier.dto.CourierResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CourierMapper {
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    CourierEntity toEntity(CourierRequestDto dto);

    CourierResponseDto toDto(CourierEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(CourierRequestDto dto,
                      @MappingTarget CourierEntity entity);

}