package dev.msouza.agenda_automotiva.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.msouza.agenda_automotiva.entities.Company;

public interface CompanyRepository extends JpaRepository<Company, Long>{

}
