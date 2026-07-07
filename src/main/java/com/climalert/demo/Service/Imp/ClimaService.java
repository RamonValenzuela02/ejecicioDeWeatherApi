package com.climalert.demo.Service.Imp;

import com.climalert.demo.Domain.Clima.Clima;
import com.climalert.demo.Repository.ClimaRepository;
import com.climalert.demo.Service.IClimaService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ClimaService implements IClimaService {
  private ClimaRepository climaRepository;

  public ClimaService(ClimaRepository climaRepository) {
    this.climaRepository = climaRepository;
  }

  public void save(Clima clima) {
    climaRepository.save(clima);
  }

  public Optional<Clima> getClima() {
    return climaRepository.getClima();
  }

  public List<Clima> getHistoricos() {
    return climaRepository.getHistoricos();
  }
}
