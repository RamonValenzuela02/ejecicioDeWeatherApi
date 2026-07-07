package com.climalert.demo.Dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherApiResponseDto(Location location,
                                    Current current) {
  @JsonIgnoreProperties(ignoreUnknown = true)
  public record Location(String name) {}

  @JsonIgnoreProperties(ignoreUnknown = true)
  public record Current(
    @JsonProperty("temp_c") double tempc,
    Integer humidity,
    Condition condition
  ) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Condition(String text) {}
  }
}
