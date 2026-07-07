package com.climalert.demo.Repository;

import com.climalert.demo.Domain.Clima.Clima;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class ClimaRepository {
  private List<Clima> historicos = new ArrayList<>();

  public void save(Clima clima) {
    historicos.add(clima);
  }

  public Optional<Clima> getClima() {
    if (historicos.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(historicos.get(historicos.size() - 1));
  }

  public List<Clima> getHistoricos() {
    return historicos;
  }
}
