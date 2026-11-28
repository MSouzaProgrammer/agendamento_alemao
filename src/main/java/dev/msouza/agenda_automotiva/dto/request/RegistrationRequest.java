package dev.msouza.agenda_automotiva.dto.request;

import jakarta.validation.Valid;

public record RegistrationRequest(
  @Valid
  CompanyRegisterRequest companyRegisterRequest,
  @Valid
  UserRegisterRequest userRegisterRequest
) {}