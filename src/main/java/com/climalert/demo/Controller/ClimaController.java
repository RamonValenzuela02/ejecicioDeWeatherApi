package com.climalert.demo.Controller;

import com.climalert.demo.Domain.Clima.Clima;
import com.climalert.demo.Repository.ClimaRepository;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/climas")
public class ClimaController {
  private ClimaRepository climaRepository;

  public ClimaController(ClimaRepository climaRepository) {
    this.climaRepository = climaRepository;
  }

  @GetMapping("/historicos")
  public List<Clima> climaHistoricos() {
    return climaRepository.getHistoricos();
  }
}
