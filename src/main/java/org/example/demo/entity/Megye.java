
package org.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "megye")
public class Megye {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nev", nullable = false, length = 100)
    private String nev;

    @Column(name = "regio", nullable = false, length = 100)
    private String regio;

    public Megye() {
    }

    public Megye(String nev, String regio) {
        this.nev = nev;
        this.regio = regio;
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

    public String getRegio() {
        return regio;
    }

    public void setRegio(String regio) {
        this.regio = regio;
    }
}
