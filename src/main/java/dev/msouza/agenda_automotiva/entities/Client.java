package dev.msouza.agenda_automotiva.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "clients")
public class Client {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;
  private String name;
  private String number;

  @OneToMany(mappedBy = "client")
  private List<Vehicle> vehicles;

  @ManyToMany
  @JoinTable(name = "company_clients", joinColumns = @JoinColumn(name = "client_id"), inverseJoinColumns = @JoinColumn(name = "company_id"))
  private List<Company> company;

  public Client() {
  }

  public Client(Long id, String name, String number, List<Vehicle> vehicles, List<Company> company) {
    this.id = id;
    this.name = name;
    this.number = number;
    this.vehicles = vehicles;
    this.company = company;
  }
}
