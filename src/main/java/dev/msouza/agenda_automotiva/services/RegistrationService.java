package dev.msouza.agenda_automotiva.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dev.msouza.agenda_automotiva.repositories.CompanyRepository;
import dev.msouza.agenda_automotiva.repositories.UserRepository;


@Service 
@Transactional 
public class RegistrationService {

  private final CompanyRepository companyRepository;
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public RegistrationService(CompanyRepository companyRepository, UserRepository userRepository,
      PasswordEncoder passwordEncoder) {
    this.companyRepository = companyRepository;
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

}
