package Entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Laptop {
    @Id
    private  int lid;
    private String Lname;
    private String Ram;
    @ManyToMany
    private List<Developer> developers;

    public int getLid() {
        return lid;
    }

    public void setLid(int lid) {
        this.lid = lid;
    }

    public String getLname() {
        return Lname;
    }

    public void setLname(String lname) {
        Lname = lname;
    }

    public String getRam() {
        return Ram;
    }

    public void setRam(String ram) {
        Ram = ram;
    }

    public List<Developer> getDevelopers() {
        return developers;
    }

    public void setDevelopers(List<Developer> developers) {
        this.developers = developers;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "lid=" + lid +
                ", Lname='" + Lname + '\'' +
                ", Ram='" + Ram + '\'' +
                ", developers=" + developers +
                '}';
    }
}
