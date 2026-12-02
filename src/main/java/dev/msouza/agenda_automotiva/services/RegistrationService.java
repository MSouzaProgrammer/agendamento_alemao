package dev.msouza.agenda_automotiva.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dev.msouza.agenda_automotiva.dto.request.RegistrationRequest;
import dev.msouza.agenda_automotiva.dto.response.CompanyResponse;
import dev.msouza.agenda_automotiva.dto.response.RegistrationResponse;
import dev.msouza.agenda_automotiva.dto.response.UserResponse;
import dev.msouza.agenda_automotiva.entities.Company;
import dev.msouza.agenda_automotiva.entities.User;
import dev.msouza.agenda_automotiva.enuns.Role;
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

  public RegistrationResponse register(RegistrationRequest registrationRequest) {
      Company company = new Company();
      company.setAddress(registrationRequest.companyRegisterRequest().address());
      company.setCnpj(registrationRequest.companyRegisterRequest().cnpj());
      company.setName(registrationRequest.companyRegisterRequest().name());

      User user = new User();
      user.setName(registrationRequest.userRegisterRequest().name());
      user.setPassword(passwordEncoder.encode(registrationRequest.userRegisterRequest().password()));
      user.setRole(Role.ADMIN);
      user.setUserName(registrationRequest.userRegisterRequest().userName());

      Company savedCompany = companyRepository.save(company);
      user.setCompany(savedCompany);
      User savedUser = userRepository.save(user);

    return new RegistrationResponse(
      new CompanyResponse(
          savedCompany.getId(),
          savedCompany.getName(),
          savedCompany.getCnpj()
      ),
      new UserResponse(
          savedUser.getId(),
          savedUser.getName(),
          savedUser.getUsername()
      ));
  }
}
