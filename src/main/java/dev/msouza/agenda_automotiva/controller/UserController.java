package dev.msouza.agenda_automotiva.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.msouza.agenda_automotiva.dto.request.RegistrationRequest;
import dev.msouza.agenda_automotiva.dto.response.RegistrationResponse;
import dev.msouza.agenda_automotiva.services.RegistrationService;
import dev.msouza.agenda_automotiva.services.UserService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/auth")
public class UserController {

  private final RegistrationService registrationService;
  private final UserService userService;
  public UserController(RegistrationService registrationService, UserService userService) {
    this.registrationService = registrationService;
    this.userService = userService;
  }

  @PostMapping("/register")
  public ResponseEntity<RegistrationResponse> register(@Valid @RequestBody RegistrationRequest registrationRequest){
    log.info("Tentativa de registro para usuário: {}",
    registrationRequest.userRegisterRequest().userName());
    RegistrationResponse registrationResponse = registrationService.register(registrationRequest);
    
    log.info("Registro realizado com sucesso. ID da empresa: {}",
    registrationResponse.company().id());
    return ResponseEntity.status(HttpStatus.CREATED).body(registrationResponse);
  }
}
