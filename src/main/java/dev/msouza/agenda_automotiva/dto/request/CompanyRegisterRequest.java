package dev.msouza.agenda_automotiva.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CompanyRegisterRequest(
  @NotBlank
  String name,
  @NotBlank
  @Size(min = 18, max = 18)
  String cnpj,
  @NotBlank
  String address
) {

}
