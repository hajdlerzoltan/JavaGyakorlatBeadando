
package org.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "helyszin")
public class Helyszin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nev", nullable = false, length = 100)
    private String nev;

    @ManyToOne
    @JoinColumn(name = "megyeid", nullable = false)
    private Megye megye;

    public Helyszin() {
    }

    public Helyszin(String nev, Megye megye) {
        this.nev = nev;
        this.megye = megye;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public Megye getMegye() {
        return megye;
    }

    public void setMegye(Megye megye) {
        this.megye = megye;
    }
}
