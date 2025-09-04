package Biblioteka.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

@Entity
@Table(name = "chelovek")
public class Chelovek {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "fio")
    @NotEmpty(message = "Field is empty...")
    private String fio;

    @Column(name = "year")
    @Min(value = 1925, message = "Wrong year format...")
    @Max(value = 2025, message = "Wrong year format...")
    private int year;

    @OneToMany (mappedBy = "owner")
    private List<Kniga> books;

    public Chelovek() {
    }

    public Chelovek(int id, String fio, int year) {
        this.id = id;
        this.fio = fio;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFio() {
        return fio;
    }

    public void setFio(String fio) {
        this.fio = fio;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public List<Kniga> getBooks() {
        return books;
    }

    public void setBooks(List<Kniga> books) {
        this.books = books;
    }
}
