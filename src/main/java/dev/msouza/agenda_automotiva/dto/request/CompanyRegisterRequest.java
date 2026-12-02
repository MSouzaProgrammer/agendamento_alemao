package dev.msouza.agenda_automotiva.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CompanyRegisterRequest(
  @NotBlank
  String name,
  @NotBlank
  @Size(min = 14, max = 14)
  String cnpj,
  @NotBlank
  String address
) {

}
