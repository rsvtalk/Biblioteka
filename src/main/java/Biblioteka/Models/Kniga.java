package Biblioteka.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotEmpty;

import java.sql.Timestamp;

@Entity
@Table(name = "kniga")
public class Kniga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    @NotEmpty(message = "Field is empty...")
    private String name;

    @Column(name = "avtor")
    @NotEmpty(message = "Field is empty...")
    private String avtor;

    @Column(name = "year")
    @Max(value = 2025, message = "Wrong year format...")
    private int year;

    @ManyToOne
    @JoinColumn(name = "id_owner")
    Chelovek owner;

    @Column(name = "date_of_taking")
    private Timestamp dateOfTaking;

    public Kniga() {
    }

    public Kniga(int id, String name, String avtor, int year) {
        this.id = id;
        this.name = name;
        this.avtor = avtor;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAvtor() {
        return avtor;
    }

    public void setAvtor(String avtor) {
        this.avtor = avtor;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Chelovek getOwner() {
        return owner;
    }

    public void setOwner(Chelovek owner) {
        this.owner = owner;
    }

    public Timestamp getDateOfTaking() {
        return dateOfTaking;
    }

    public void setDateOfTaking(Timestamp dateOfTaking) {
        this.dateOfTaking = dateOfTaking;
    }

    public Boolean isOverdue() {
        if (dateOfTaking == null) return false;
        return System.currentTimeMillis() - getDateOfTaking().getTime() > 604800000;
    }
}
