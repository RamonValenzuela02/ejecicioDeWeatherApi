package com.climalert.demo.Mappers;

import com.climalert.demo.Domain.Clima.Clima;
import com.climalert.demo.Dto.WeatherApiResponseDto;

public class Mapper {

  public static Clima toDomain(WeatherApiResponseDto apiResponseDto) {
    return new Clima(
      apiResponseDto.location().name(),
      apiResponseDto.current().humidity(),
      apiResponseDto.current().tempc()
    );
  }
}
