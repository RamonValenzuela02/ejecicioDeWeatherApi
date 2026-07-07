package com.climalert.demo.Component.ConsumoApi;

import static com.climalert.demo.Mappers.Mapper.toDomain;

import com.climalert.demo.Domain.Clima.Clima;
import com.climalert.demo.Dto.WeatherApiResponseDto;
import com.climalert.demo.Exceptions.CiudadNoEncontradaException;
import com.climalert.demo.Exceptions.ExternalApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class ConsumoDeApiService {
  private final RestTemplate restTemplate;
  @Value("${weather.api.base-url}")
  private String baseUrl;

  @Value("${weather.api.key}")
  private String apiKey;

  @Value("${weather.api.ciudad}")
  private String ciudad;

  public ConsumoDeApiService(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  public Clima getNuevoClima() {
    String url = UriComponentsBuilder.fromUriString(baseUrl + "/current.json")
      .queryParam("key", apiKey)
      .queryParam("q", ciudad)
      .toUriString();

    try {
      WeatherApiResponseDto response = restTemplate.getForObject(url, WeatherApiResponseDto.class);
      if (response == null) {
        throw new ExternalApiException("Respuesta vacia");
      }
      return toDomain(response);
    }catch (HttpClientErrorException.BadRequest e) {
      throw new CiudadNoEncontradaException(ciudad, e);
    }catch (HttpClientErrorException.Unauthorized e) {
      throw new ExternalApiException("Api key invalida", e);
    }catch(HttpClientErrorException e){
      throw new ExternalApiException("Error del servidor");
    }catch (ResourceAccessException e){
      throw new ExternalApiException("timeout o error de red consultando",e);
    }
  }
}
