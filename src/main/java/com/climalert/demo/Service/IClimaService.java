package com.climalert.demo.Service;

import com.climalert.demo.Domain.Clima.Clima;
import java.util.List;
import java.util.Optional;

public interface IClimaService {
  void save(Clima clima);
  Optional<Clima> getClima();
  List<Clima> getHistoricos();
}
