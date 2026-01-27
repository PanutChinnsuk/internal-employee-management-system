package com.project.infrastructure.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class EntityMapperService {
    private final ModelMapper modelMapper;

    public EntityMapperService(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public <S,D> D globalMapper(final S source, final Class<D> destination) {
        return this.modelMapper.map(source, destination);
    }
}
