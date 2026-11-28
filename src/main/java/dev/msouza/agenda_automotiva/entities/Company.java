package dev.msouza.agenda_automotiva.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "companies")
@Setter
@Getter
public class Company {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;
  private String name;
  private String cnpj;
  private String address;

  @OneToMany(mappedBy = "company")
  private List<Agenda> agendas;

  @ManyToMany(mappedBy = "company")
  private List<Client> clients;

  @OneToMany(mappedBy = "company")
  private List<User> users;

  public Company() {
  }

  public Company(Long id, String name, String cnpj, String address, List<Agenda> agendas, List<Client> clients,
      List<User> users) {
    this.id = id;
    this.name = name;
    this.cnpj = cnpj;
    this.address = address;
    this.agendas = agendas;
    this.clients = clients;
    this.users = users;
  }
}
