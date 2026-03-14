package com.movies.movies.mapper;

public interface GenericMapper<RQ, RP, M> {
    M fromDtoToModel(RQ dto);

    RP fromModelToDto(M model);
}
