
package org.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "torony")
public class Torony {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "darab", nullable = false)
    private Integer darab;

    @Column(name = "teljesitmeny", nullable = false)
    private Integer teljesitmeny;

    @Column(name = "kezdev", nullable = false)
    private Integer kezdev;

    @ManyToOne
    @JoinColumn(name = "helyszinid", nullable = false)
    private Helyszin helyszin;

    public Torony() {
    }

    public Torony(Integer darab, Integer teljesitmeny,
                  Integer kezdev, Helyszin helyszin) {
        this.darab = darab;
        this.teljesitmeny = teljesitmeny;
        this.kezdev = kezdev;
        this.helyszin = helyszin;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getDarab() {
        return darab;
    }

    public void setDarab(Integer darab) {
        this.darab = darab;
    }

    public Integer getTeljesitmeny() {
        return teljesitmeny;
    }

    public void setTeljesitmeny(Integer teljesitmeny) {
        this.teljesitmeny = teljesitmeny;
    }

    public Integer getKezdev() {
        return kezdev;
    }

    public void setKezdev(Integer kezdev) {
        this.kezdev = kezdev;
    }

    public Helyszin getHelyszin() {
        return helyszin;
    }

    public void setHelyszin(Helyszin helyszin) {
        this.helyszin = helyszin;
    }
}
