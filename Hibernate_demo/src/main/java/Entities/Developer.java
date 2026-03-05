package Entities;
import Entities.Laptop;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class Developer {
    @Id
    private int id;
    private String name;
    private String Tech;
    @ManyToMany(mappedBy ="developers")
    private List<Laptop> laptops;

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

    public String getTech() {
        return Tech;
    }

    public void setTech(String tech) {
        Tech = tech;
    }

    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    @Override
    public String  toString() {
        return "Developer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", Tech='" + Tech + '\'' +
                ", laptops=" + laptops +
                '}';
    }
}
