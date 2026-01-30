package model;

import java.math.BigDecimal;

public class Employee {
    private int id;
    private String nom;
    private String poste;
    private double salaire;

    // Constructeurs, getters et setters
    public Employee(int id, String name, String department, BigDecimal salary) {}
    public Employee(int id, String nom, String poste, double salaire) {
        this.id = id;
        this.nom = nom;
        this.poste = poste;
        this.salaire = salaire;
    }

    public Employee(String name, String department, BigDecimal salary) {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return nom; }
    public void setName(String nom) { this.nom = nom; }

    public String getDepartment() { return poste; }
    public void setPoste(String poste) { this.poste = poste; }

    public double getSalary() { return salaire; }
    public void setSalaire(double salaire) { this.salaire = salaire; }
}