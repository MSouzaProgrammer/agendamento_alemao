package dev.msouza.agenda_automotiva.dto.response;

import jakarta.validation.Valid;

public record RegistrationResponse(
   @Valid
  CompanyResponse company,
   @Valid
  UserResponse user) {}
